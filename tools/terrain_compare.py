"""Genera art/terrain_5m_vs_30m.png: el mismo corte de carretera sobre una malla de 5 m (MDT05) y otra de 30 m.

La malla de 30 m se obtiene promediando bloques de 6x6 celdas del mismo MDT05, así que la comparación usa
exactamente el mismo terreno y solo cambia la resolución.

Uso: python tools/terrain_compare.py <MDT05.tif> [salida.png]
"""
import sys
import numpy as np
import rasterio
from PIL import Image, ImageDraw, ImageFont

SRC = sys.argv[1]
OUT = sys.argv[2] if len(sys.argv) > 2 else "art/terrain_5m_vs_30m.png"
LINE_LEN = 3000.0   # m del corte completo
WINDOW = 600.0      # m del detalle ampliado
FINE, COARSE = 5.0, 30.0
BLOCK = int(COARSE / FINE)

with rasterio.open(SRC) as ds:
    dem = ds.read(1).astype("float64")
    left, top = ds.bounds.left, ds.bounds.top
    nodata = ds.nodata
if nodata is not None:
    dem[dem == nodata] = np.nan

H, W = dem.shape
# Malla gruesa: media de bloques de 6x6 (las celdas con algún dato vacío quedan vacías)
Hc, Wc = H // BLOCK, W // BLOCK
coarse = dem[:Hc * BLOCK, :Wc * BLOCK].reshape(Hc, BLOCK, Wc, BLOCK).mean(axis=(1, 3))


def bilinear(grid, cell, x, y):
    """Elevación bilineal en coordenadas del mundo (x este, y norte); NaN fuera de la malla o sobre huecos."""
    gx = (np.asarray(x) - left) / cell - 0.5
    gy = (top - np.asarray(y)) / cell - 0.5
    x0 = np.floor(gx).astype(int)
    y0 = np.floor(gy).astype(int)
    inside = (x0 >= 0) & (y0 >= 0) & (x0 + 1 < grid.shape[1]) & (y0 + 1 < grid.shape[0])
    x0c, y0c = np.clip(x0, 0, grid.shape[1] - 2), np.clip(y0, 0, grid.shape[0] - 2)
    fx, fy = gx - x0c, gy - y0c
    v = (grid[y0c, x0c] * (1 - fx) * (1 - fy) + grid[y0c, x0c + 1] * fx * (1 - fy)
         + grid[y0c + 1, x0c] * (1 - fx) * fy + grid[y0c + 1, x0c + 1] * fx * fy)
    return np.where(inside, v, np.nan)


def profile(grid, cell, p0, p1, step):
    """Muestras a lo largo del segmento p0->p1 en el centro de cada celda de longitud `step`."""
    length = float(np.hypot(p1[0] - p0[0], p1[1] - p0[1]))
    n = int(length // step)
    s = (np.arange(n) + 0.5) * step
    ux, uy = (p1[0] - p0[0]) / length, (p1[1] - p0[1]) / length
    return s, bilinear(grid, cell, p0[0] + ux * s, p0[1] + uy * s)


# --- Búsqueda del corte: 3 km con una subida clara y relieve variado, sin huecos de datos ---
best, best_score = None, -1.0
x_min, x_max = left + 1000, left + W * FINE - 1000
y_min, y_max = top - H * FINE + 1000, top - 1000
for x0 in np.arange(x_min, x_max, 600.0):
    for y0 in np.arange(y_min, y_max, 600.0):
        for ang in np.radians(np.arange(0, 180, 30)):
            p1 = (x0 + LINE_LEN * np.cos(ang), y0 + LINE_LEN * np.sin(ang))
            s, z = profile(dem, FINE, (x0, y0), p1, 25.0)
            if len(z) < 100 or np.isnan(z).any():
                continue
            gain = abs(z[-1] - z[0])
            if not 120.0 <= gain <= 300.0:
                continue
            grade = np.diff(z) / 25.0
            if np.abs(grade).max() > 0.22:  # pendientes de carretera: se descartan acantilados y canteras
                continue
            score = float(np.std(grade)) * (1.0 + 0.002 * gain)
            if score > best_score:
                best, best_score = (x0, y0, p1), score
if best is None:
    sys.exit("No se encontró un corte válido")
x0, y0, p1 = best
p0 = (x0, y0)
# Orientado de menor a mayor altura: se lee como una subida
_, z_probe = profile(dem, FINE, p0, p1, 25.0)
if z_probe[0] > z_probe[-1]:
    p0, p1 = p1, p0

s5, z5 = profile(dem, FINE, p0, p1, FINE)


def coarse_profile():
    s = (np.arange(int(LINE_LEN // COARSE)) + 0.5) * COARSE
    length = float(np.hypot(p1[0] - p0[0], p1[1] - p0[1]))
    ux, uy = (p1[0] - p0[0]) / length, (p1[1] - p0[1]) / length
    return s, bilinear(coarse, COARSE, p0[0] + ux * s, p0[1] + uy * s)


s30, z30 = coarse_profile()
n30 = min(len(s30), int(len(s5) * FINE // COARSE))
s30, z30 = s30[:n30], z30[:n30]

# Referencia fina remuestreada a las posiciones de la malla gruesa (para medir el error)
z5_at_30 = np.interp(s30, s5, z5)
rmse = float(np.sqrt(np.nanmean((z30 - z5_at_30) ** 2)))

# Detalle ampliado: la ventana de 600 m donde más se separan las dos mallas
nwin5, nwin30 = int(WINDOW / FINE), int(WINDOW / COARSE)
best_w, best_d = 0, -1.0
for w0 in range(0, len(s5) - nwin5, int(COARSE / FINE)):
    seg_s = s5[w0:w0 + nwin5]
    d = np.nanmax(np.abs(np.interp(seg_s, s30, z30) - z5[w0:w0 + nwin5]))
    if d > best_d:
        best_w, best_d = w0, d
start_m = s5[best_w] - FINE / 2
start_m = max(0.0, round(start_m / COARSE) * COARSE)
end_m = start_m + WINDOW


def window(s, z, step):
    m = (s - step / 2 >= start_m - 1e-6) & (s + step / 2 <= end_m + 1e-6)
    return s[m], z[m]


w5s, w5z = window(s5, z5, FINE)
w30s, w30z = window(s30, z30, COARSE)
max5 = float(np.nanmax(np.abs(np.diff(w5z) / FINE))) * 100
max30 = float(np.nanmax(np.abs(np.diff(w30z) / COARSE))) * 100
print(f"Corte {p0} -> {p1}; ventana {start_m:.0f}-{end_m:.0f} m; RMSE {rmse:.2f} m; "
      f"pendiente máx 5 m {max5:.1f} %, 30 m {max30:.1f} %, diferencia máx {best_d:.1f} m")


# --- Dibujo ---
SCALE = 2
Wpx, Hpx = 1400, 1180
img = Image.new("RGB", (Wpx * SCALE, Hpx * SCALE), "#0d1117")
d = ImageDraw.Draw(img)


def nice_range(lo, hi, step):
    return np.floor(lo / step) * step, np.ceil(hi / step) * step


def font(size, bold=False):
    name = "arialbd.ttf" if bold else "arial.ttf"
    try:
        return ImageFont.truetype(f"C:/Windows/Fonts/{name}", size * SCALE)
    except OSError:
        return ImageFont.load_default()


def grade_color(g):
    g *= 100
    for limit, col in [(-10, "#041E42"), (-5, "#004B87"), (-2, "#0072CE"), (0, "#41B6E6"), (3, "#388E3C"),
                       (5, "#FBC02D"), (8, "#F57C00"), (10, "#E65100"), (13, "#D32F2F"), (17, "#B71C1C")]:
        if g < limit or (limit in (-10, -5, -2) and g <= limit):
            return col
    return "#7a0000"


def T(x, y, text, size, fill="#e6edf3", bold=False, anchor="la"):
    d.text((x * SCALE, y * SCALE), text, font=font(size, bold), fill=fill, anchor=anchor)


def L(x0_, y0_, x1_, y1_, fill, width=1):
    d.line([(x0_ * SCALE, y0_ * SCALE), (x1_ * SCALE, y1_ * SCALE)], fill=fill, width=int(width * SCALE))


def R(x0_, y0_, x1_, y1_, fill):
    d.rectangle([x0_ * SCALE, y0_ * SCALE, x1_ * SCALE - 1, y1_ * SCALE - 1], fill=fill)


T(40, 22, "Same road, same terrain: 30 m grid vs 5 m grid", 26, bold=True)
T(40, 58, f"{LINE_LEN / 1000:.0f} km cross-section sampled from the Spanish MDT05 model; the 30 m grid is built from the same data", 15, "#8b949e")

zmin, zmax = nice_range(float(np.nanmin(np.concatenate([w5z, w30z]))) - 2, float(np.nanmax(np.concatenate([w5z, w30z]))) + 2, 10.0)
PX0, PX1 = 90, 1360


def panel(top_y, height, title, steps, zs, step, color_note, right_text):
    base_y = top_y + height
    R(PX0, top_y, PX1, base_y, "#161b22")
    # Rejilla horizontal de elevación (cada 10 m)
    n_lines = int(round((zmax - zmin) / 10.0))
    for k in range(n_lines + 1):
        zz = zmin + 10.0 * k
        yy = base_y - (zz - zmin) / (zmax - zmin) * height
        L(PX0, yy, PX1, yy, "#30363d", 1)
        T(PX0 - 8, yy, f"{zz:.0f} m", 13, "#8b949e", anchor="rm")
    px_per_m = (PX1 - PX0) / WINDOW
    # Columnas de la malla: una por celda; el color usa la pendiente en un tramo de ~20 m (5 m) o 60 m (30 m)
    half = 2 if step == FINE else 1
    for i, (sm, z) in enumerate(zip(steps, zs)):
        a, b = max(i - half, 0), min(i + half, len(zs) - 1)
        gr = (zs[b] - zs[a]) / ((b - a) * step) if b > a else 0.0
        xa = PX0 + (sm - step / 2 - start_m) * px_per_m
        xb = PX0 + (sm + step / 2 - start_m) * px_per_m
        ytop = base_y - (z - zmin) / (zmax - zmin) * height
        R(xa, ytop, xb, base_y, grade_color(gr))
        L(xa, ytop, xb, ytop, "#ffffff", 1.2)
    # Líneas verticales de la malla
    for sm in steps:
        xa = PX0 + (sm - step / 2 - start_m) * px_per_m
        L(xa, top_y, xa, base_y, "#0d1117", 0.6)
    T(PX0, top_y - 30, title, 20, bold=True)
    T(PX1, top_y - 28, right_text, 17, "#f0b429", True, "ra")
    return base_y


b1 = panel(130, 300, "30 m x 30 m grid (default terrain resolution)", w30s, w30z, COARSE, "",
           f"{len(w30z)} cells in {WINDOW:.0f} m  -  up to {best_d:.1f} m off the real terrain")
# Referencia fina sobre la malla gruesa: lo que se pierde
px_per_m = (PX1 - PX0) / WINDOW
pts = []
for sm, z in zip(w5s, w5z):
    pts.append(((PX0 + (sm - start_m) * px_per_m) * SCALE, (b1 - (z - zmin) / (zmax - zmin) * 300) * SCALE))
d.line(pts, fill="#ffffff", width=2 * SCALE)
T(PX1 - 6, 134, "white line = 5 m terrain", 14, "#e6edf3", anchor="ra")

b2 = panel(520, 300, "5 m x 5 m grid (MDT05)", w5s, w5z, FINE, "",
           f"{len(w5z)} cells in {WINDOW:.0f} m  -  follows the real terrain")

# Vista general de los 3 km con ambos perfiles
OV_TOP, OV_H = 920, 170
ov_x0, ov_x1 = PX0, PX1
oz_min, oz_max = nice_range(float(np.nanmin(z5)) - 4, float(np.nanmax(z5)) + 4, 20.0)
R(ov_x0, OV_TOP, ov_x1, OV_TOP + OV_H, "#161b22")
T(PX0, OV_TOP - 30, f"Full {LINE_LEN / 1000:.0f} km cross-section", 20, bold=True)
T(PX1, OV_TOP - 28, f"average error of the 30 m grid: {rmse:.1f} m", 17, "#f0b429", True, "ra")
for k in range(int(round((oz_max - oz_min) / 20.0)) + 1):
    zz = oz_min + 20.0 * k
    yy = OV_TOP + OV_H - (zz - oz_min) / (oz_max - oz_min) * OV_H
    L(ov_x0, yy, ov_x1, yy, "#30363d", 1)
    T(ov_x0 - 8, yy, f"{zz:.0f} m", 13, "#8b949e", anchor="rm")
def ov_xy(sm, z):
    return ((ov_x0 + sm / LINE_LEN * (ov_x1 - ov_x0)) * SCALE,
            (OV_TOP + OV_H - (z - oz_min) / (oz_max - oz_min) * OV_H) * SCALE)
poly = [ov_xy(sm, z) for sm, z in zip(s5, z5)]
d.polygon(poly + [ov_xy(s5[-1], oz_min), ov_xy(s5[0], oz_min)], fill="#2b4a3a")
d.line(poly, fill="#ffffff", width=2 * SCALE)
d.line([ov_xy(sm, z) for sm, z in zip(s30, z30)], fill="#f0b429", width=3 * SCALE)
# Marca de la ventana ampliada
xa, _ = ov_xy(start_m, oz_min)
xb, _ = ov_xy(end_m, oz_min)
d.rectangle([xa, OV_TOP * SCALE, xb, (OV_TOP + OV_H) * SCALE], outline="#58a6ff", width=2 * SCALE)
for i, (col, label) in enumerate([("#ffffff", "5 m grid"), ("#f0b429", "30 m grid")]):
    L(PX0 + 12 + i * 150, OV_TOP + 16, PX0 + 42 + i * 150, OV_TOP + 16, col, 3)
    T(PX0 + 50 + i * 150, OV_TOP + 16, label, 14, "#e6edf3", anchor="lm")
T(PX0 + 12 + 300, OV_TOP + 16, "blue box = zoomed section above", 14, "#58a6ff", anchor="lm")
T(PX1, OV_TOP + OV_H + 24, "Distance along the road (km)", 13, "#8b949e", anchor="ra")
for km in range(int(LINE_LEN // 1000) + 1):
    xx, _ = ov_xy(km * 1000.0, oz_min)
    T(xx / SCALE, OV_TOP + OV_H + 10, f"{km}", 13, "#8b949e", anchor="ma")
T(40, Hpx - 26, "Data: MDT05 CC-BY 4.0 scne.es, Instituto Geográfico Nacional. 30 m grid = 6x6 block average of the same data.", 13, "#6e7681")

img = img.resize((Wpx, Hpx), Image.LANCZOS)
img.save(OUT, optimize=True)
print("Guardado", OUT)
