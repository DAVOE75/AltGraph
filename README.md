<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="ALTGRAPH Logo" width="150" />
</p>
# ALTGRAPH (v3.0 EVOLUTION)
<p>Read in: <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README.md"> English</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_es.md"> Español</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_fr.md"> Français</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_it.md"> Italiano</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_de.md"> Deutsch</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_pt.md"> Português</a></p>

<p align="center">
 <a href="https://github.com/DAVOE75/ALTGRAPH/releases/latest"><img src="https://img.shields.io/github/v/release/DAVOE75/ALTGRAPH?style=flat-square&logo=android&logoColor=white&label=Release&color=00C853" alt="Latest Release" /></a>
 <a href="https://github.com/DAVOE75/ALTGRAPH/releases"><img src="https://img.shields.io/github/downloads/DAVOE75/ALTGRAPH/total?style=flat-square&logo=github&logoColor=white&label=Downloads&color=0091EA&_v=1" alt="Total Downloads" /></a>
 <img src="https://img.shields.io/badge/Device-Karoo_2_•_Karoo_3-1B1B1B?style=flat-square&logo=googlemaps&logoColor=00E676" alt="Karoo Compatibility" />
 <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/LICENSE"><img src="https://img.shields.io/github/license/DAVOE75/ALTGRAPH?style=flat-square&label=License&color=455A64" alt="License" /></a>
 <a href="https://buymeacoffee.com/davoe75"><img src="https://img.shields.io/badge/Donate-Buy_Me_a_Coffee-FF813F?style=flat-square&logo=buy-me-a-coffee&logoColor=white" alt="Buy Me A Coffee" /></a>
</p>

**ALTGRAPH** is a next-generation professional altimetry and cycling performance extension for **Hammerhead Karoo** computers (Karoo 2 and Karoo 3) developed by **hesiOX** using the official `karoo-ext` SDK.
It revolutionizes traditional cycling elevation profiles by featuring a **Suite of 7 Altimetry 3D Visualization Models**, biomechanical telemetry, real-time metabolic pacing analysis, and spoken audio cues.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo.png" alt="ALTGRAPH Logo" width="350" />
</p>

## VERSION 3.0.55: CLIMB MODE, NEW FONTS AND SMARTER STRATEGIST

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055.png" alt="Climb mode" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055_b.png" alt="Climb mode on a steeper block" width="270" />
</p>

- **Climb mode** (Strategist and Clinometer): when a climb starts the colours follow the gradient of the active block, with an entry flash and beep, the climb name and category, a progress bar, and a "SUMMIT" banner with your time at the top. Optional text shadow. The name is read from the route climbs, the same as the climb profile.
- **Strategist**: choose the two big figures (distance, time to next summit, time to finish, elevation, VAM, gradient, finish time, altitude, distance to summit).
- **Clinometer**: two-part scale (compressed top end), panel reorganised into cards, Wahoo palette with 11 bands, silver ALTGRAPH© plate and the long needle hidden behind the inner arc.
- **Fonts**: new data font (Saira, Saira Narrow, Oswald, SIL OFL) for numbers across all views, independent from the text font.
- **Map**: the route and the Horizon line on the map now use the colour scheme you chose.
- **Horizon**: 500 m prediction distance and further road-following improvements.

## VERSION 3.0.54: CLINOMETER SECOND ARC, SIDE ARCS, ZONES AND GLOW

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_3054.png" alt="Clinometer with side arcs" width="270" />
</p>

- **Double arc is now configurable**: the inner arc can show average gradient, speed, power, heart rate or cadence, with optional two needles.
- **Zones**: heart rate in 5 zones from your max HR and power in 7 zones from your FTP, with the zone shown as "Z3". The speed arc uses tachometer colours (mph if you use imperial units).
- **Side arcs** for the open ring, near-closed circle and compass ring: pick a data for the left and the right side, each with its own scale, zone colours and a sliding pointer.
- **Glow**: a soft inner glow in the colour of each zone in all 15 designs, with intensity and radius sliders and a single-colour option.
- Separate switches to show or hide the scale of the main gauge and of the secondary arcs. White needle with a thin outline in the gradient colour, and the big number is centred on its digits.
- **Horizon (free ride)**: Strategist blocks use the same gradients as the 3D view and stay anchored while you ride, the route no longer sticks to a straight line or to the previous street, road names change faster, and the Clinometer uses the Horizon gradient when the Karoo reports 0 %.
- A deactivated route no longer lingers on the map, and the Strategist uses the font chosen in Style.

## VERSION 3.0.53: CLINOMETER, REDESIGNED STRATEGIST AND SMARTER 5 m TERRAIN

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053.png" alt="Altimetry Strategist and Clinometer" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_b.png" alt="Altimetry Strategist with the double arc Clinometer" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_c.png" alt="Altimetry Strategist with the thermometer Clinometer" width="270" />
</p>

### Clinometer (new ELITE field)

A gauge for the current gradient, like a car speedometer but for slope. Add the **Clinometer** data field to a ride profile and set it up in **ELITE > Clinometer**:

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_styles.png" alt="The 15 Clinometer designs" width="640" />
</p>

- **15 designs**, each shown with a thumbnail in the selector: arc, half circle, open ring, blocks, thin arc, no needle, near-closed circle, double arc (average + current), compass ring, vertical thermometer, live profile, effort zones, arc with trend arrow, horizontal bar and bubble level.
- **Scale**: full (-20% to +20%), climbs only (0% to 30%), mixed (-10% to +25%) or your own From/To. Colours are spread in proportion to the range, with intense red from 17% to 25% and black above.
- **Ticks** every 1%, 5% and 10%. The numbers can be all of them or only the minimum, 0 and the maximum.
- **Three configurable fields** below: current, average and maximum gradient, altitude, ascent, descent, distance, speed, average speed, power, heart rate and cadence, each with its own icon.
- Gradient colours follow your colour scheme, the font follows the Style tab, and the "%" is small and raised, as in the 3D chart.
- **Effort zones / max-min gradients** design: under the figure you can show the current effort zone (name and range), the lowest and highest gradient of the route so far, both, or nothing.
- If the Karoo gives no gradient (for example a simulator with a fixed altitude), the gauge uses the gradient of the loaded route.

### Altimetry Strategist, redesigned

- New clean layout: remaining distance and time to the top in large figures, plus the next blocks.
- It now follows the **2D panel**: block size, number of blocks, or the new **total distance ("Next X m / km")** option. It works with a route, with the Tactical Horizon and in free riding.
- **Where you are**: your block has a thin white border and is shaded as you advance. With the moving beacon, finished blocks darken and the next set loads when you reach the last one.
- The **radar theme** (Oasis, Crucible, Mist, Force field) is applied to the blocks. Figures are white with a fine outline and shadow, always with one decimal and a small raised "%".
- The attack alert is now a compact banner that no longer covers the data.

### Smarter 5 m terrain with a route loaded

Where a 5 m province pack covers the route, the route profile is refined with it, keeping the route's own altitude on bridges and tunnels. In the test route the ascent went from 802 m to 819 m.

### Tactical Horizon

- New **Prefer main roads** option: at a junction the exit is chosen by road class (main, secondary, local, tracks).
- Sub-block size now offers **Auto** (default) and **20 m**.
- The junction marker shows a roundabout (○), a crossing (+) or a doubt (?).

### Other improvements

- Larger gradient labels in the climb viewer, using the free space between neighbours.
- Natural beacon colours, and the radar rider takes the colour of the beacon.

## VERSION 3.0.50: GRADIENT COLOUR SCHEMES, GROUPED SETTINGS AND HORIZON IMPROVEMENTS (3.0.30 – 3.0.50)

### Gradient colour schemes

New selector under **Style > Profile Styles & Colours > Gradient colour scheme**, with 11 palettes. Each option shows its colour strip in the drop-down. It applies to the 3D profile, the route bar, the map, the header and the climb viewer. The classic AltGraph scale stays the default.

Each strip runs left to right from a steep descent to a wall (over 17%). The small numbers above show the gradient (%) each colour stands for:

| Scheme | Colours | Style |
|---|---|---|
| **AltGraph** (default) | <img src="art/schemes/altgraph.svg?v=2" width="330" alt="AltGraph" /> | The classic scale |
| **Wahoo** | <img src="art/schemes/wahoo.svg?v=2" width="240" alt="Wahoo" /> | Wahoo-inspired: greys, greens, yellow, orange and maroon |
| **Viridis** | <img src="art/schemes/viridis.svg?v=2" width="270" alt="Viridis" /> | Colour-blind friendly |
| **Magma** | <img src="art/schemes/magma.svg?v=2" width="270" alt="Magma" /> | Lava style |
| **Turbo** | <img src="art/schemes/turbo.svg?v=2" width="270" alt="Turbo" /> | Vivid rainbow |
| **Cividis** | <img src="art/schemes/cividis.svg?v=2" width="270" alt="Cividis" /> | Colour-blind friendly |
| **Alpenglow** | <img src="art/schemes/alpenglow.svg?v=2" width="270" alt="Alpenglow" /> | Alpine sunset |
| **Ocean to fire** | <img src="art/schemes/ocean-fire.svg?v=2" width="270" alt="Ocean to fire" /> | Cold descents, warm climbs |
| **Terrain** | <img src="art/schemes/terrain.svg?v=2" width="270" alt="Terrain" /> | Physical-map look |
| **Neon** | <img src="art/schemes/neon.svg?v=2" width="270" alt="Neon" /> | Modern bike-computer look |
| **Amber mono** | <img src="art/schemes/amber.svg?v=2" width="270" alt="Amber mono" /> | Sober and elegant |

### Clearer settings

* Every tab (Style, 3D, 2D, VAM, Pro and Elite) is organised into **collapsible groups**: coloured cards with an icon, a summary of their options and an arrow. Available in all six languages.
* The light chart background now lives under *Profile Styles & Colours*.

### 3D header and Karoo data

* Eight more Karoo stats for the 3D header: ascent, grade, normalized power, elevation, speed, distance, W/kg and average power. Without a route you can also show power, heart rate and cadence. A missing reading shows "--".
* Fixed: average speed stayed at 0. It now uses its own moving average when Karoo does not provide one.
* Option to round the 3D chart gradients to whole numbers (off by default, one decimal).
* Header: the unit no longer overlaps the title, thin column separators, no negative distance labels, large numbers no longer overlap with XL/XXL fonts, and a new XXL font size.

### Charts

* Automatic vertical axis with presets, a 5% bottom margin, faster animation and a vertical exaggeration selector (x5 to x40).
* Optional block separator lines, an option to hide elevation marker lines (the text stays), an optional flat 2D profile and zoom buttons configurable per chart.
* Climb viewer: X-axis distance labels no longer overlap and the gear wall hatching is cleaner.
* 2D TV profile: texts fit the available space without overflowing or overlapping, the "Climb list" title is gone and summit names are always placed when there is room.

### Tactical Horizon (no route)

* Fixes: after 180° U-turns on the same road, roundabouts treated as one-way, predicted road cut short at very short segments (the 0% ahead on straight roads) and the view stuck at 500 m.
* The predictive distance is separated from zoom, with an option to match the zoom to the radar. It is the default view, and tapping the chart steps down through shorter distances and loops back. Options from 1 to 10 km, plus 15 and 20 km.
* Alerts without a route, pan buttons, beacon at 20%, street name fallback and a map line showing the full predictive distance.
* After finishing a loaded route, or leaving it on a detour, the view falls back to the Tactical Horizon until you rejoin the route.

### Routes

* **Route ridden in the opposite direction** (Karoo option): distances, ascent and climbs now reset correctly.
* Ride distance taken from Karoo and progress reset on circular routes.
* No continuous scrolling with the fixed beacon, and better recognition of roundabout exits and main-road continuation.

### 5 m × 5 m terrain resolution for SPAIN

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/firma_mdt05_blanca_pequena.png" alt="ALTGRAPH Logo" width="600" />
</p>

<p align="center">
 <img src="art/terrain_5m_vs_30m.png?v=1" alt="Same 3 km road sampled on a 30 m grid and on a 5 m grid" width="900" />
</p>

**Same road, two grid resolutions.** A 3 km cross-section of the MDT05 model: the 30 m grid (the usual default resolution) turns the road into large steps and smooths away the small rises and dips, while the 5 m grid follows the real terrain. In the 600 m detail above the 30 m grid is up to 1.7 m away from the 5 m terrain, and 0.4 m on average over the whole section (the 5 m grid is the reference, so this measures the detail lost at 30 m, not absolute accuracy). The 30 m grid in the figure is built from the same MDT05 data, so only the resolution changes.

* The province index is bundled and visible offline, and now includes Granada, Guadalajara, Huelva and Huesca.

---

## VERSION 3.0.29: TACTICAL HORIZON, NO-ROUTE MAP AND 5 m TERRAIN ACROSS SPAIN

* **3D header without a route**: you can now choose current speed and average speed, alongside ascent, distance, elevation and grade fields. Configure them under **PRO > 3D header without a route**.
* **Improved Road Horizon**: more reliable road recognition beneath the rider at junctions, connected streets and areas with sparse road data, with sticky road selection and better off-map recovery.
* **Predicted map line**: when no route is loaded, displays the predicted road ahead coloured by gradient. It can be enabled or disabled and supports smooth colour transitions under **PRO**.
* **Loaded routes**: routes continue to work as destination navigation, preserving the route polyline, climbs and map overlay.
* **5 m terrain**: available for 22 provinces: A Coruña, Albacete, Alicante, Almería, Asturias, Badajoz, Barcelona, Bizkaia, Burgos, Cantabria, Castellón, Ceuta, Ciudad Real, Cuenca, Cáceres, Cádiz, Córdoba, Madrid, Murcia, Valencia, Álava and Ávila.

---

## VERSION 3.0.27: ROAD HORIZON AND 5 m TERRAIN FOR SPAIN
The latest releases add a forecast of the road ahead when no route is loaded, more accurate terrain, and the tools to manage it.

### Road Horizon (forecast without a route)

* Shows the elevation profile of the road ahead when no route is loaded, in the 3D view and in the altimetry radar. It follows the road you are on using the Karoo's own offline maps and a terrain model, and draws the next kilometres with the usual gradient colours.
* Uses the same beacon modes as routes: a fixed beacon at 20% of the window (20% behind you, 80% ahead) or a moving beacon with page jumps. The block grid stays anchored to the road, so percentages and colours do not change as you ride.
* Junctions: when the road ahead is unclear, the profile keeps drawing. Choose the rule it follows: left, straight, right; the street with the same name; or the smallest turn. An optional "?" marks where the guess begins, and if you turn off, it recalculates by itself.
* Recognises the road you are on from your recent track, whichever way it is drawn in the map data, and prefers the nearest road. Optional preference for cycle lanes. Bridges and tunnels are drawn flat, and roundabouts take the exit that continues your direction.
* Clear messages instead of a misleading flat profile: no offline map, no road detected or no terrain data.
* Calibrates the heights with the barometer, shows a "terrain confidence" level and can learn small corrections from your own rides.
* Options in the **PRO tab** (Road Horizon card): horizon zoom (500 m steps up to 30 km), sub-block size (50, 100, 250 or 500 m), terrain smoothing, heading when stopped, where to show it (radar, 3D or both), steep-climb alert, maximum grade, and a reset button. Every option has a short description and follows the metric or imperial setting.
* It only applies to free rides: with a route loaded, everything works as before.

### 5 m terrain by province (Spain)

* Optional terrain with 5 m resolution from the **MDT05** of the Instituto Geográfico Nacional (CNIG), installed province by province from the PRO tab. The selector appears when the Spain map (`spain.map`) is in the Karoo's offline maps.
* Available now: A Coruña, Albacete, Alicante, Almería, Asturias, Badajoz, Barcelona, Bizkaia, Burgos, Cantabria, Castellón, Ceuta, Ciudad Real, Cuenca, Cáceres, Cádiz, Córdoba, Madrid, Murcia, Valencia, Álava and Ávila. You can delete a province at any time to free space, and where none is installed the 30 m terrain is used.
* In tests on about 58 km of recorded rides around Alicante, the typical error of the predicted height change over the next 500 m dropped from about 2.3 m to under 1 m. Results may vary in other areas.
* Terrain data: Obra derivada de MDT05 CC-BY 4.0 scne.es (Instituto Geográfico Nacional).

### Terrain management

* The 30 m terrain downloads over Wi-Fi (optionally over mobile data) for the area around you, with a radius from 10 to 210 km. A "Download terrain now" button turns green when everything is there.
* Delete the downloaded terrain with one button, or let AltGraph delete the terrain you no longer use after 30, 60, 90 or 180 days.
* Terrain is stored in AltGraph's own folder, so it needs no storage permission.

### Zoom and controls

* Zoom in and zoom out are available as Karoo bonus actions, for remotes that can trigger them (the Karoo keeps its own buttons for page navigation).
* The altimetry radar always follows the map zoom, and the Global 3D can optionally follow the radar zoom.
* Optional zoom by speed for loaded routes: from 250 m at low speed up to 5 km at high speed.

### Test with a recorded ride

* A button in the PRO tab replays a GPX file and reports how much of the predicted road and heights match the real ride.

---

## VERSION 3.0: EVOLUTION

Version 3.0 makes AltGraph easier to set up, clearer in sunlight and more useful on the road.

* **Settings templates** (Style tab): Mountain, Flat and gravel, Race and Clean apply a set of visual options at once. The chosen template stays marked until you change something. They never touch your FTP, weight, licence, voice alerts or gearing. Includes "Reset visual settings".
* **White background and Poster style**: charts with a white background and a Poster style (black body, gold block lines, side scale bar); zoom buttons and climb viewer texts adapted to light mode.
* **Vertical scale fitted to the visible stretch** (optional): the profile adapts to the elevations you see (3-point median, headroom, sea-level rule, hysteresis) and shows the vertical exaggeration (e.g. `14x`).
* **Points of interest filter**: a master switch opens the list of Hammerhead types (aid station, ATM, bar, coffee, viewpoint, water, winery…). Points are filtered by their real type, not by their name.
* **Next resupply** (optional): distance to the next water, aid, food, coffee, shop, gas station or bar point on your route.
* **Estimated arrival time and climbing rate** (optional): arrival computed from your average moving speed, and elevation gained per hour.
* **Climb viewer**: optional difficulty score (Fiets-like index) and a voice summary at the summit with your time, average gradient and VAM.
* **Altimetric radar**: respects the rounded corners of the Karoo, the left strip is filled with the route already ridden, the ridden stretch is shaded together with its percentages, the % shows even when a stretch is longer than the screen and the max gradient is placed where it happens.
* **More flexible 3D header**: the route name and the gradients (current, average and max) are separate toggles; optional scale bar, optional black gradient text on yellow and orange, and hairpin lines readable on a white background.
* **Details**: smaller, rounded, aligned zoom and page-step buttons; no "OASIS" badges; continuous block separators.
* **More reliable accumulated elevation**: the elevation used by the milestones and the voice summary filters barometer noise and slow drift (a climb only counts once it exceeds 2 m).
* **Metric or imperial units** (Style tab): the texts of the charts, the radar, the climb viewer, the TV 2D profile and the settings panel switch to feet and miles. Voice announcements follow the chosen units too.
* **Optional block scale legend**: the "Each block = X / Each sub-block = Y" text under the 3D chart can be hidden, and the profile then gains that space (the Clean template hides it).

---

## VERSION 2.8: CUSTOMIZABLE BEACON, DRIVETRAIN & RECOMMENDED GEAR

* **Rider beacon in Global 3D**: exact distance-based positioning (no offset) plus size, shape (circle, diamond, arrow) and color options in the settings panel.
* **Recommended gear**: computed from the gradient at your exact route position and your **drivetrain** (chainrings and cassette configurable in the 3D tab). The climb viewer shows "Rec. ⚙ XxY" based on the climb's average gradient.
* **New KGhost cyclist icon**: white with inner black border for the virtual rival, red fill with deep red border for the rider; slimmer, shorter arrow between both.
* **New defaults**: TV 2D rotation and climb highlighting enabled; power bar, isometric perspective bar, energy bar and Strava segments disabled.
* "Training Zone Bar" label translated into all 6 languages.
* **3D beacon behaviour**: choose a fixed beacon (at 20%, the graph scrolls; default) or a moving beacon with page jumps. Blocks are now anchored to the route, so their percentages and colours no longer change as you ride.
* **Route distance**: total and remaining distance on the 3D graph. Hiding the recommended gear moves the profile down and makes it taller.
* **Cleaner profile (optional)**: merge neighbouring blocks of the same colour (Off / Auto by zoom / Always) and hide percentages within a range (e.g. -2 to 2).
* **"Clean" gradient label (optional)**: tall white number with no box, a thin outer border and shadow, and a small % like a degree symbol. Uses your font and applies to Global 3D and the climb viewer.
* **3D improvements**: gradient labels stay above the ridden-section shading, the label grows with zoom, the ruler shows sub-block distances at high zoom, and hairpins get a small vertical line on the graph.
* **Map**: the gradient overlay and its smoothing are redrawn when you change the setting.
* **Version 2.9.2**: recommended gear now uses the real gradient just ahead of the rider (no lag versus the blocks); with no header, the gear badge moves under the zoom buttons and the graph moves down and grows taller; "Route/Left" is larger, below the elevation line and uses your font; percentages of already-ridden blocks are dimmed; new option to merge neighbouring blocks within a gradient margin (0 = off, the block uses the average and its colour).
* **Version 2.9.3**: recommended gear by effort (target cadence: climbs 70-85, flat 85-95, descents 90-100 rpm; speed estimated from FTP, weight and heart rate); total and remaining elevation gain next to "Route/Left", with an option to place them on the left or right; each block's percentage always fits inside the profile; gear badge under the zoom buttons in landscape too, with the graph lower.
* **Version 2.9.4**: fixed the zoom and page-step buttons in the Global 3D graph (the page buttons were covering the zoom); smaller page buttons that match the visible circle; instant redraw on every press.
* **Version 2.9.5**: the elevation gain next to "Route/Left" is now optional (off by default) and the data moves up into the zoom-button row; the ruler shows more decimals (9.95 km); roads ridden twice are split on the map (out and back, one on each side).
* **Version 2.9.6**: the zoom buttons now move to the top whenever "Show data in header" is off, even if "Show max gradient" is still on.
* **Version 2.9.7**: climb alert (an in-ride banner 400 m before each climb with its name, length, grade and category), dark and light panel with a sun/moon switch, one FTP setting shared by the whole app, and a tidier settings layout. The unfinished virtual pacer option was removed.
* **Version 2.9.8**: display & sunlight visibility enhancements for **TV 2D Profile**:
  * **Remaining profile line in high-contrast white** (`#E0E0E0`), making upcoming elevation profiles sharp and clear under bright sunlight and polarized sunglasses.
  * **Cut-down vertical cyclist line**: bounded to the elevation profile height so it no longer crosses the entire screen or overlays the minimap.
  * **Elevation gain completed and remaining**: displayed directly underneath completed distance (`+Xm`) and remaining distance (`-Ym`).
  * **Smart edge detection for remaining metrics**: when approaching the route end and remaining figures run out of margin space, they automatically shift to the left of the cyclist line to prevent text clipping.
  * **High-contrast climb list & completed status**: passes rendered in crisp white and vivid amber; completed summits feature a checkmark badge (`✓ Done` / `✓ Superado`).
* **Versions 2.9.9 and 2.9.10**: TV 2D profile in vertical mode: the rider's vertical line reaches the top of the elevation profile and the km/elevation labels sit at the top of the white line, next to the line that separates the minimap from the chart.
* **Version 2.9.11**: the Climb List moves down in vertical mode so it no longer sticks to the title.
* **Versions 2.9.13 to 2.9.16** (fixes): on out-and-back routes along the same road, the leg matching the direction of travel is chosen (it no longer jumps to the return leg while you are still climbing, and the profile no longer runs backwards); climbs and map lines from the previous route no longer remain when you load another route; in TV 2D vertical, the horizontal km/elevation labels are clamped at both ends and the minimap uses the full width when there are no climbs.
* **Version 2.9.17**: new **white chart background** option; horizontal km/elevation labels in TV 2D vertical; panel layout fixes for all languages; the chosen font and size apply to the whole 3D profile; directional hillshade.
* **Version 2.9.18**: new optional **vertical scale fitted to the visible stretch** (3D profile, off by default): the terrain shape stays visible at short zooms. It is optional because, at some zooms, a 1.5 % slope can look like a mountain pass.
* **Version 2.9.19**: new **Poster** style for the white background (black body, gold block lines and white gradient numbers); zoom buttons and climb viewer texts adapted to light mode; the ridden section is dimmed in Classic and lightened in Poster; in the 3D header, the route name and the gradients (current, average and max) are separate toggles; in the 2D profile, remaining values no longer carry a minus sign.
* **Version 2.9.20**: Poster polish: continuous block separator lines in every mode; smaller, rounded, translucent zoom buttons with centred symbols; page-step buttons aligned with the zoom buttons; the route name adjusts the position of the zoom, gear and step buttons.
* **Version 2.9.21**: side scale bar in the Poster style; wind arrows moved away from the ribbon; the summit marker replaces the block elevation when they coincide; classic white mode gradient labels with white fill, black border and dark shadow.
* **Version 2.9.22**: fit-axis refinements: the peak always stays inside the chart, sea-level rule, 20 % hysteresis, tunable constants and a **vertical exaggeration** tag (e.g. `14x`); flat block fill (no haze) in the classic white background; no "OASIS" badges in the climb profile.
* **Version 2.9.23**: the fitted axis uses a median filter and leaves headroom (the data takes 70 % of the height, vertical factor 15, 30 m minimum); **black gradient text on yellow and orange** (optional); optional **side scale bar** for the 3D route chart and the climb profile (on by default); hairpin lines are black with a white border on a white background; **points of interest filter** with a master switch that opens the list of Hammerhead types (aid station, ATM, bar, coffee, viewpoint, water, winery…).

---

## VERSION 2.3: TERRAIN SURFACE AUDIO CUES (GRAVEL / MTB / ASPHALT) & VOICE SELECTOR

In version 2.3, AltGraph expands the **Voice Copilot** capabilities with terrain awareness and enhanced acoustic personalization:

* **Terrain Surface Sector Alerts (Gravel / Trail / Asphalt)**:
  * Detects surface transitions via route waypoints/POIs (`gravel`, `grava`, `ripio`, `sterrato`, `kies`, `trail`, `sendero`, `mtb`, `singletrack`, `asfalto`, `asphalt`, `road`, `paved`).
  * Spoken audio cues upon approaching/entering each sector, specifying the surface type and sector distance before the next transition. Example: *"Entering gravel sector, for 2.4 kilometers"* or *"Entering trail sector, for 800 meters"*.
  * Dedicated toggle in **ELITE > Voice Copilot** settings.
* **Female / Male Voice Selector**:
  * Select between feminine or masculine voice pitch and timbre in Voice Copilot settings for personalized spoken audio.
* **Refined Copilot Precision & Timing**:
  * Fine-tuned summit countdown triggers (500m & 100m) ensuring zero lag.
  * Corrected position logic for the virtual rival (Ghost) when leading or being overtaken.
  * Full localization across all 6 supported languages (English, Spanish, German, French, Italian, Portuguese).

---

## VERSION 2.2: PROFESSIONAL VOICE COPILOT (BLUETOOTH AUDIO)

> [!NOTE]
> **Audio Requirement on Karoo 2 and Karoo 3**: The internal built-in speaker/buzzer on Hammerhead Karoo devices is engineered at the hardware level solely for fixed-volume system beeps (radar and turn alerts). To hear synthesized human voice announcements (Text-to-Speech) from the Copilot, **a Bluetooth audio device is required** (standard earbuds, bone conduction headphones like Shokz, or a compact handlebar-mounted Bluetooth speaker). Connecting a Bluetooth device will automatically enable the multimedia volume slider in the Karoo interface.

In version 2.2, AltGraph introduces a comprehensive **Voice Copilot Alert System** running in the background via Bluetooth, configured in the **ELITE** settings:

* **Climbs and Summits Announcements**:
  * Speaks approaching climb starts with pass name, length, average grade, and official category.
  * Climb kilometer markers: speaks each completed climb kilometer along with current gradient.
  * Dual summit notifications: warning at 500 meters and final countdown at 100 meters to summit.
* **Steeper Slope Ahead Alerts**:
  * Continuously evaluates upcoming route meters and warns when average upcoming gradient exceeds the rider's chosen threshold (configurable at 6%, 7%, 8%, 9%, 10%, or 12%). Example: *"Slope steepens: next 500 meters at 10.4 percent average."*
* **Slope Relief and False Flat Detection**:
  * Notifies riders when a steep climb flattens out, providing advance notice for recovery.
* **Wall and Extreme Ramps**:
  * Early warning for extreme grades of 15% or higher to allow timely gear shifting.
* **Hairpin Bends (Apex Cues)**:
  * Spoken alerts ahead of sharp switchback turns and steep hairpins.
* **Elevation Gain Milestones**:
  * Spoken notification upon completing vertical gain milestones (every 250m or 500m) along with current altitude.
* **Periodic Ride Summary**:
  * Spoken periodic report (configurable every 3, 5, 10, 15, or 20 km) with total distance, average speed, and accumulated elevation gain.
* **Low Cadence Warning in Climbs**:
  * Proactive warning when cadence drops below 60 rpm on gradients exceeding 8% to prevent muscle stall.
* **Anaerobic W'bal Depletion Warning**:
  * Urgent audio prompt when anaerobic battery dips below 20% to help meter energy expenditure.
* **KGhost Rival Audio Pacing**:
  * Periodic spoken gap updates (distance and time) against your virtual rival (Ghost), customizable every 500m, 1 km, 2 km, or 5 km.
  * Instant overtake alerts: announces immediately when you take the lead or when the Ghost passes you.
* **Water Points (POIs)**:
  * Audio notification when within 150 meters of fountains or water refills mapped on your route.
* **Acoustic Fidelity and Smart Audio Architecture**:
  * Pre-chime attention tone: plays a brief chime before speech to wake up Bluetooth headsets and prevent clipped syllables.
  * Tailored voice cadence (0.95x) for crisp clarity through wind noise.
  * Native TextToSpeech engine with automatic audio focus ducking and dynamically prioritized anti-spam queuing.

---

## VERSION 2.0: REVOLUTIONARY HIGHLIGHTS

### 1. Thermal Slope Shading & Dynamic Apex (Volumetric 3D Relief)
* **Faux-3D Hillshading**: Replaces flat fills with simulated directional overhead light over slope edges, generating realistic topographical relief and sculpted polygon volume.
* **Hairpin Apex Pins**: Identifies severe turns and nails floating pins showing local grade and remaining climb distance.

### 2. Target Cadence & Virtual Gear Wall (Mechanical Telemetry)
* **Gear Wall**: Fractures steep profile sections with carmine hatching (`GEAR WALL`) on ramps ≥16% where standard cadence cannot be sustained.
* **Projected Gear Ratio**: Real-time badge suggesting optimal chainring/cog combinations (`34x32`, `34x34`) to protect rhythm.

### 3. Grand Tour W'bal Burn Rate & Failure Point (Metabolic Pacing)
* **Dynamic W'bal Line**: Continuous anaerobic battery depletion and recovery tracking based on FTP and W'.
* **Estimated Failure Point**: Projects the exact distance ahead on the elevation profile where reserves will exhaust at the current burn rate.

---

The most anticipated feature for elite cycling and gran fondos: **define with pinpoint accuracy which climbs are true mountain passes, preventing automatic algorithms from splitting climbs in two due to intermediate flats or false flats**.

### How it works:
1. **Detection via POIs in your route (Komoot, Strava, RideWithGPS, or Karoo Dashboard)**:
 - Mark a start point: `START: ClimbName` or `INICIO: ClimbName` (e.g., `START: Col du Tourmalet`).
 - Mark a summit point: `SUMMIT: ClimbName` or `CIMA: ClimbName` (e.g., `SUMMIT: Col du Tourmalet`).
 - *Or Summit only*: If you only mark `SUMMIT: Alpe d'Huez`, AltGraph intelligently traces backward along the terrain to find the natural valley climb start.
2. **Official & Overridden Categorization**:
 - **Automatic Vuelta a España / APM Standard**: AltGraph computes exact distance, cumulative elevation gain, average gradient, and awards the official category (4th, 3rd, 2nd, 1st, or Hors Catégorie / HC).
 - **Manual Forced Category**: Append your chosen category in brackets (e.g., `SUMMIT: Stelvio [HC]`, `[1C]`, or `[2C]`) and the system honors it directly.
3. **Total Precedence**:
 - User climbs **override and replace any automatically detected climb** that overlaps, unifying broken climbs and displaying the real name in the **Climb Viewer**, **TV Profile 2D**, and **Route Bar**.
4. **Route-Level & Global GPS Persistence (Dashboard-Style)**:
 - **Route-Level**: Climbs are saved for the active route. When re-loading the route in future rides without original POIs, AltGraph remembers and restores your climbs instantly.
 - **Global GPS Catalog**: Each climb is cataloged with its precise start and summit GPS coordinates. Any route traversing those same coordinates automatically recognizes and activates the climb!
5. **Redesigned Cyclist Icons**:
 - New aerodynamic time-trial / triathlon vector cyclists (tucked aero posture, teardrop helmet, pro race bike), enlarged for optimal legibility inside the alert bar.

## NEW INTEGRATION: KGHOST WIDGET IN ALTIMETRY RADAR (v1.0.85 ELITE)

In Radar Elite Features, you can now enable the **[KGhost](https://github.com/lockevod/KGhost) Gap**, giving you a live head-to-head tactical widget against your virtual Ghost rider directly on the Altimetry Radar alert bar:
- **Professional Dual Cyclist Rendering**: Real rider in burgundy red and Ghost rider in metallic light grey with subtle drop shadows, linked by a dynamic arrow pointing directly at the current leader.
- **Real-Time Tactical Positioning**: If you lead, your cyclist appears ahead (on the right in horizontal mode, or on top in vertical mode). If the Ghost leads, it visually takes the front.
- **Live Performance Metrics**: High-precision real-time gap in time and distance (e.g., `+4:46 / +3.7 km`).
- **Smart Alternation**: Smoothly cycles every 4 seconds between the Ghost widget and tactical climb/wall alerts to ensure you never miss upcoming gradient challenges.
- **Special Thanks & Collaboration**: This feature is made possible thanks to the extension and close collaboration with the [**KGhost**](https://github.com/lockevod/KGhost) application developed for Hammerhead Karoo. Using this feature requires having the [**KGhost**](https://github.com/lockevod/KGhost) app installed, and we extend our sincere gratitude to their development team for their collaboration in advancing cycling performance tracking.

<p align="center">
 <img src="art/screenshot_kghost_settings.png" width="230" alt="KGhost Gap Setting in Radar Elite" />
 <img src="art/screenshot_kghost_radar.png" width="230" alt="KGhost Widget on Altimetry Radar" />
</p>

## VERSION 1.0.80: BASE MAP ROUTE COLOR SMOOTHING & OPTIMIZED ICONS

- **Smooth Grade Transitions on Base Map**: Just like in classic radar view, added the option to blend and smooth color transitions along the colored route polyline on the base map.
- **Official Standardized Icons**: Perfect square aspect ratio mipmap generation for ultra-crisp display in Karoo's About section and Extension Store.
- **Full Multi-Language Support**: Complete translations across Spanish, English, French, Italian, German, and Portuguese.

## VERSION 1.0.78: TV PROFILE 2D (ELITE)

- **TV Profile 2D (ELITE Novelty)**: A new visual data field replicating grand cycling television broadcast profiles (Giro / Tour / Vuelta). It renders the stage silhouette and dynamically fills the ridden area in real time with your chosen neon tone (**Tour de France Yellow**, **Giro d'Italia Pink**, **La Vuelta Red**, Classics Green, Cyan, or Clean White).
- **Climb Detection & Centered Climb List**: High-contrast light grey pass shading and route minimap tracking, accompanied by a centered climb breakdown (categories, distances, and average grades).
- **90° Landscape Rotation**: Includes an exclusive Elite menu toggle to rotate the chart 90º for maximum visual width on Karoo.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/rutapuritoTV.png" width="500" alt="TV Profile White" />
</p>
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv.png" width="250" alt="TV Profile Yellow" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv1.png" width="250" alt="TV Profile Pink" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltvve.png" width="250" alt="TV Profile Red" />
</p>

## VERSION 1.0.44: DYNAMIC PACING & SMOOTH GRADIENTS

- **Power Guide / Pacing (ELITE Novelty)**: Intelligent pacing system integrated into the Altimetry Radar. Based on your FTP, Altgraph calculates ideal watts for each section of the climb in real time, displaying live tactical strategy cues on screen (e.g., ` TARGET: 240W` or ` PUSH: 300W`). Your personal sports director on your handlebars!
- **Smooth Gradients (ELITE Novelty)**: Option to smooth visual transitions between gradient blocks in the Altimetry Radar. Colors merge seamlessly to produce an elegant continuous elevation flow.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_smooth_gradients_v2.png" width="400" alt="Smooth Gradients" /></p>

## VERSION 1.0.43: TERRAIN SURFACE TEXTURES (GRAVEL/MTB)

- **Surface Texturing (ELITE Novelty)**: New Elite Control Panel toggle to render terrain textures on the 3D ribbon. Dynamically overlays Gravel patterns (dark stippling) and Trail markers (crisscrossed trail lines) onto the elevation gradient.

* Note: Currently runs in preview mode to showcase the graphics engine. Surface data will automatically bind to road telemetry once Hammerhead unlocks surface metadata in their developer SDK.*

## STABILITY, RESOLUTION & TRACKING ENGINE (v1.0.10 - v1.0.40)

- **Custom Radar Resolution (ELITE Novelty)**: Lock Radar resolution to **20m, 50m, 100m, 150m, 300m, 500m, or 1km** instead of automatic scaling.
- **Armored GPS Tracking Engine**: Completely rewritten GPS interpolation across polyline routes. Eliminates resets to km 0 and distance calculation quirks during route recalculations or Climb Detect pass trim.
- **Black Gap Display Fix**: Clean block-width calculation ensuring the radar extends seamlessly to the screen edges.
- **Minimalist Icon**: Modernized official Karoo app icon.
- **Native Translations**: 100% full translations in English, Spanish, French, Italian, German, and Portuguese.
- **OTA Updates**: Streamlined in-app update checks reading `manifest.json`.

## VERSION 1.0.9: ELITE GRADIENT ZONES HISTOGRAM

- **Gradient Zones (Histogram %)**: Visual data field displaying time and distance breakdown across 8 gradient tiers (Descent to Extreme >17%). Perfectly matched with Radar color coding.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_gradient_zones.png" width="300" alt="Gradient Zones" /></p>

## VERSION 1.0.5: DYNAMIC SCALE & MAP ROUTE GRADIENT MATCH

- **Optional Dynamic Warnings**: Toggle 'Wall', 'Next Summit', and 'Meters to Top' banners on/off in Elite Settings to maximize graph canvas.
- **Gradient-Matched Route Line**: Real-time colored polyline on Karoo maps perfectly synchronized with the 3D Radar palette.

| Full Colored Route | Steep Section Detail | Individual Climb View |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors.png" width="220" alt="Route 1" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_2.png" width="220" alt="Route 2" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_3.png" width="220" alt="Pass View" /> |

## VERSION 1.0.0: ALTIMETRY RADAR & PRO EXPERIENCE

### Altimetry Radar (3D Map Overlay)
Superimposes prospective elevation terrain directly onto your navigation map on Karoo.
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_radar_altimetrico.png" width="400" alt="Radar Altimetrico" />
</p>

### Key Improvements:
- **Training Zone Bar**: 7-zone power or heart rate color bar anchored to the bottom edge.
- **Precision Zoom Controls (+ / -)**: Fine-tune down to 50-meter blocks.
- **Horizontal Pan (< / >)**: Scroll ahead along the upcoming stage profile.
- **Native Landscape Mode**: Complete 90° orientation support for horizontal mounts.
- **Real-Time Rider Beacon**: Animated beacon tracking progress along the profile curve.

## Real Karoo 3 Screenshots

| Style Settings | Data Field Menu | Full Dashboard |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_settings_estilo.png" width="220" alt="Style Panel" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_data_selection.png" width="220" alt="Selection Menu" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_dashboard_completo.png" width="220" alt="Full Dashboard" /> |

| 3D Altimetry (200m) | 3D Altimetry (1km) | 3D Altimetry (10km) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile.png" width="220" alt="3D Profile 200m" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_1km.png" width="220" alt="3D Profile 1km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_10km.png" width="220" alt="3D Profile 10km" /> |

| 3D Altimetry (20km) | 3D Altimetry (200km) | Climb Viewer (Cat 3) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_20km.png" width="220" alt="3D Profile 20km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_200km.png" width="220" alt="3D Profile 200km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer.png" width="220" alt="Climb Viewer Cat 3" /> |

| Climb Viewer (HC) | Climb Viewer (Isometric) | Isometric GPS (Global) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_especial.png" width="220" alt="Climb Viewer HC" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_iso.png" width="220" alt="Climb Viewer Iso" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_gps.png" width="220" alt="GPS Isometric" /> |

---

## Suite of 6 Revolutionary Altimetry Models
Switch seamlessly between 6 visual perspectives in the ** Style** settings tab:
1. ** Classic 3D (Default)**: Clean beveled 3D profile, gentle monochromatic 0–15% shading, rotated elevation marks, and high-contrast badges.
2. ** Isometric Horizon (`Horizonte Iso`)**: Cockpit 3D horizon perspective with runway center dashes and dynamic headlight tilting to upcoming grade.
3. ** Tactical Oasis & Cruicibles (`Oasis Tácticos`)**: Blue-highlighted recovery flats (` OASIS`) and crimson crucible alerts for brutal ramps (` WALL`).
4. ** Force Field & Fatigue (`Campo Fuerza`)**: Gravitational tension lines, kinetic base sine wave, and floating VAM target guides.
5. ** Obsidian & Plasma Monolith (`Monolito`)**: Dark sculpted crystalline obsidian with radiant inner plasma core.
6. ** Global Isometric Map (`GPS Real`)**: Real isometric bird’s-eye wireframe built directly from GPS track coordinates.

### High Visibility Intense Gradient Scale

| Gradient Range | Color | Hue | Riding Feel / Terrain |
| :--- | :---: | :--- | :--- |
| **≤ -10.0%** | | Dark navy blue | Very steep descent |
| **-10.0% to -5.0%** | | Dark blue | Medium descent |
| **-5.0% to -2.0%** | | Medium blue | Mild descent |
| **-2.0% to < 0.0%** | | Light sky blue | False flat downhill |
| **0.0% to 3.0%** | | Intense forest green | Flat / Gentle incline |
| **3.0% to 5.0%** | | Strong yellow | Moderate climb |
| **5.0% to 8.0%** | | Intense orange | Demanding climb |
| **8.0% to 10.0%** | | Dark terracotta orange | Steep ramp |
| **10.0% to 13.0%** | | Intense red | Severe wall |
| **13.0% to 17.0%** | | Dark garnet red | Extreme wall |
| **> 17.0%** | | Jet black | Extreme grade (>17%) |

### 50m Quantum Rolling Window and Physical Advance
* The rider beacon physically ascends the upper contour of the slope from 0 to 50m.
* Upon completing each 50-meter increment, the window cleanly translates 50m to the left without abrupt scale jumps.

### Zero-Allocation Architecture for Karoo 3
* Memory allocation-free rendering canvas: zero background Garbage Collector (GC) pauses.
* Real-time `Bitmap` and `Canvas` buffer reuse.

---

## ALTGRAPH vs Native Karoo Climber
ALTGRAPH does not replace Karoo's native Climber, but elevates it by delivering an **all-in-one graphical perspective**:
- **Continuous Rolling Feed**: Elevation updates smoothly with every pedal stroke rather than jumping through static bar chunks.
- **Multiple Visual Models**: 6 futuristic rendering engines versus a single fixed view.
- **Tap Zoom Switching**: Seamlessly toggle between 200m, 1km, 10km, 20km, and 50km scales on the fly.
- **Fatigue Grade (GF)**: Scientific climb index derived from APM (Altimetrías de Puertos de Montaña) algorithms.
- **Independent Climb Viewer**: Full-screen stage analysis with Vuelta/Tour rating categories.

---

## Installation on Karoo 2 and Karoo 3
Built on the official `karoo-ext` SDK, installation requires **no root** and is 100% safe.

**Via Sideloading (Recommended for Karoo 3):**
1. Download `app-release.apk` from the latest [GitHub Releases](https://github.com/DAVOE75/ALTGRAPH/releases).
2. Transfer it to your Karoo using the official **Hammerhead Companion** smartphone app.
3. Once installed, ALTGRAPH checks for future updates automatically.

**Via ADB (Advanced):**
1. Enable Developer Options and USB Debugging on your Karoo device.
2. Connect to PC and execute: `adb install -r app-release.apk`

---

#### Fonts

Saira and Oswald are included under the [SIL Open Font License 1.1](app/src/main/assets/fonts/OFL-Saira-Oswald.txt) (Copyright 2020 The Saira Project Authors, Copyright 2016 The Oswald Project Authors). They are used unmodified, as bundled font files; the license text is shipped with the app.

#### License

Copyright © 2026 David García Pascual. **All rights reserved.** The ALTGRAPH code and assets are the author's original work and are published for viewing only. Copying, modifying, redistributing or reusing them in other projects is not allowed without prior written permission. See [LICENSE](LICENSE). ELITE features are currently free and will become a paid subscription in the future.

---

## Support the Project

If you enjoy ALTGRAPH and would like to support ongoing development:

<div align="center">
 <a href="https://buymeacoffee.com/hesiox" target="_blank">
 <img src="https://img.shields.io/badge/_Buy_Me_A_Coffee-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black" alt="Buy Me A Coffee" />
 </a>
</div>

