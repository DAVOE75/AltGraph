<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="ALTGRAPH Logo" width="150" />
</p>
# ALTGRAPH (v3.0 EVOLUTION)
<p>Lesen auf: <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README.md"> English</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_es.md"> Español</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_fr.md"> Français</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_it.md"> Italiano</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_de.md"> Deutsch</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_pt.md"> Português</a></p>

**ALTGRAPH** ist eine professionelle Höhen- und Leistungserweiterung der nächsten Generation für **Hammerhead Karoo** Fahrradcomputer (Karoo 2 und Karoo 3), entwickelt von **hesiOX** unter Verwendung des offiziellen `karoo-ext` SDKs.
Es revolutioniert die Radsport-Höhenmessung durch eine **Suite von 7 3D-Höhenvisualisierungsmodellen**, biomechanische Telemetrie, metabolische Echtzeit-Pacing-Analyse und Sprachansagen.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="ALTGRAPH Logo" width="350" />
</p>

## VERSION 3.0.55: ANSTIEGSMODUS, NEUE SCHRIFTEN UND BESSERER STRATEGE

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055.png" alt="Climb mode" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055_b.png" alt="Climb mode on a steeper block" width="270" />
</p>

- **Anstiegsmodus** (Stratege und Neigungsmesser): Zu Beginn eines Anstiegs folgen die Farben der Steigung des aktiven Blocks, mit Blitz und Signalton, Name und Kategorie, Fortschrittsbalken und »GIPFEL«-Banner mit deiner Zeit. Optionaler Textschatten. Der Name stammt aus den Anstiegen der Route, wie im Anstiegsprofil.
- **Stratege**: Wähle die zwei großen Zahlen (Distanz, Zeit zum nächsten Gipfel, Zeit bis zum Ziel, Höhenmeter, VAM, Steigung, Ankunftszeit, Höhe, Distanz zum Gipfel).
- **Neigungsmesser**: zweiteilige Skala (oberes Ende gestaucht), Panel in Karten gegliedert, Wahoo-Palette mit 11 Stufen, silbernes ALTGRAPH©-Schild und lange Nadel hinter dem inneren Bogen.
- **Schriften**: neue Datenschrift (Saira, Saira Narrow, Oswald, SIL OFL) für die Zahlen in allen Ansichten, unabhängig von der Textschrift.
- **Karte**: Route und Horizont-Linie auf der Karte nutzen jetzt das gewählte Farbschema.
- **Horizont**: 500 m Vorhersagedistanz und weitere Verbesserungen beim Folgen der Straße.

## VERSION 3.0.54: ZWEITER BOGEN DES NEIGUNGSMESSERS, SEITENBÖGEN, ZONEN UND LEUCHTEN

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_3054.png" alt="Clinometer with side arcs" width="270" />
</p>

- **Der Doppelbogen ist jetzt konfigurierbar**: Der innere Bogen zeigt durchschnittliche Steigung, Geschwindigkeit, Leistung, Herzfrequenz oder Trittfrequenz, optional mit zwei Zeigern.
- **Zonen**: Herzfrequenz in 5 Zonen nach Ihrer Max-HF und Leistung in 7 Zonen nach Ihrer FTP, die Zone wird als "Z3" angezeigt. Der Geschwindigkeitsbogen nutzt Drehzahlmesser-Farben (mph bei imperialen Einheiten).
- **Seitenbögen** für offenen Ring, fast geschlossenen Kreis und Kompassring: Wählen Sie links und rechts je ein Datum, mit eigener Skala, Zonenfarben und gleitendem Zeiger.
- **Leuchten**: ein weiches inneres Leuchten in der Farbe der jeweiligen Zone in allen 15 Designs, mit Reglern für Intensität und Radius und einer Einfarb-Option.
- Eigene Schalter zum Ein- und Ausblenden der Skala des Hauptinstruments und der Nebenbögen. Weißer Zeiger mit feinem Rand in der Steigungsfarbe, die große Zahl wird auf ihre Ziffern zentriert.
- **Horizont (freie Fahrt)**: Die Strategie-Blöcke nutzen dieselben Steigungen wie die 3D-Ansicht und bleiben beim Fahren verankert, die Strecke bleibt nicht mehr auf einer Geraden oder der vorherigen Straße, Straßennamen wechseln schneller, und der Neigungsmesser nutzt die Horizont-Steigung, wenn Karoo 0 % meldet.
- Eine deaktivierte Route bleibt nicht mehr auf der Karte, und der Stratege nutzt die unter Stil gewählte Schrift.

## VERSION 3.0.53: NEIGUNGSMESSER, NEUER STRATEGE UND SCHLAUERES 5-m-GELÄNDE

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053.png" alt="Höhenstratege und Neigungsmesser" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_b.png" alt="Höhenstratege mit dem Doppelbogen-Neigungsmesser" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_c.png" alt="Höhenstratege mit dem Thermometer-Neigungsmesser" width="270" />
</p>

### Neigungsmesser (neues ELITE-Feld)

Eine Anzeige für die aktuelle Steigung, wie ein Tacho im Auto, nur für die Neigung. Füge das Feld **Neigungsmesser** einem Fahrprofil hinzu und richte es unter **ELITE > Neigungsmesser** ein:

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_styles.png" alt="Die 15 Designs des Neigungsmessers" width="640" />
</p>

- **15 Designs**, jedes mit Vorschaubild in der Auswahl: Bogen, Halbkreis, offener Ring, Blöcke, dünner Bogen, ohne Nadel, fast geschlossener Kreis, Doppelbogen (Durchschnitt + aktuell), Kompassring, vertikales Thermometer, Live-Profil, Belastungszonen, Bogen mit Trendpfeil, horizontale Leiste und Wasserwaage.
- **Skala**: komplett (-20 % bis +20 %), nur Anstiege (0 % bis 30 %), gemischt (-10 % bis +25 %) oder eigene Werte mit Von/Bis. Die Farben verteilen sich im Verhältnis zum Bereich, mit intensivem Rot von 17 % bis 25 % und Schwarz darüber.
- **Skalenstriche** alle 1 %, 5 % und 10 %. Die Zahlen können alle oder nur Minimum, 0 und Maximum sein.
- **Drei konfigurierbare Felder** darunter: aktuelle, durchschnittliche und maximale Steigung, Höhe, Anstieg, Abstieg, Strecke, Geschwindigkeit, Durchschnittsgeschwindigkeit, Leistung, Puls und Kadenz, jeweils mit eigenem Symbol.
- Die Farben folgen deinem Farbschema, die Schrift dem Tab Stil, und das „%“ ist klein und hochgestellt, wie im 3D-Diagramm.
- Design **Belastungszonen / max.-min. Steigung**: unter der Zahl kannst du die aktuelle Belastungszone (Name und Bereich), die niedrigste und höchste Steigung der Route bisher, beides oder nichts anzeigen.
- Liefert der Karoo keine Steigung (z. B. ein Simulator mit fester Höhe), nutzt die Anzeige die Steigung der geladenen Route.

### Höhenstratege, neu gestaltet

- Neues, klares Layout: Restdistanz und Zeit bis zum Gipfel in großen Zahlen, dazu die nächsten Blöcke.
- Er folgt jetzt dem **2D-Panel**: Blockgröße, Blockanzahl oder die neue Option **Gesamtstrecke („Nächste X m / km“)**. Es funktioniert mit Route, mit dem Taktischen Horizont und im freien Fahren.
- **Wo du bist**: Dein Block hat einen feinen weißen Rand und wird beim Fahren schattiert. Beim beweglichen Marker dunkeln fertige Blöcke ab, und beim letzten Block wird die nächste Gruppe geladen.
- Das **Radar-Thema** (Oase, Tiegel, Nebel, Kraftfeld) wird auf die Blöcke angewendet. Die Zahlen sind weiß mit feiner Kontur und Schatten, immer mit einer Dezimalstelle und einem kleinen, hochgestellten „%“.
- Der Angriffsalarm ist jetzt ein kompaktes Band, das die Daten nicht mehr verdeckt.

### Schlaueres 5-m-Gelände bei geladener Route

Wo ein 5-m-Provinzpaket die Route abdeckt, wird das Routenprofil damit verfeinert; auf Brücken und in Tunneln bleibt die Höhe der Route erhalten. Auf der Testroute stieg der Anstieg von 802 m auf 819 m.

### Taktischer Horizont

- Neue Option **Hauptstraßen bevorzugen**: An einer Kreuzung wird die Ausfahrt nach Straßenklasse gewählt (Haupt-, Neben-, örtliche Straße, Wege).
- Die Sub-Blockgröße bietet jetzt **Auto** (Standard) und **20 m**.
- Die Kreuzungsmarkierung zeigt Kreisverkehr (○), Kreuzung (+) oder Zweifel (?).

### Weitere Verbesserungen

- Größere Steigungsbeschriftungen im Anstiegsfenster, die den Platz zwischen Nachbarn nutzen.
- Natürliche Markerfarben; der Radarfahrer übernimmt die Farbe des Markers.

## VERSION 3.0.50: STEIGUNGSFARBEN, GRUPPIERTE EINSTELLUNGEN UND HORIZONT-VERBESSERUNGEN (3.0.30 – 3.0.50)

### Steigungs-Farbschemata

Neue Auswahl unter **Stil > Profilstile & Farben > Steigungs-Farbschema** mit 11 Paletten. Jede Option zeigt ihren Farbstreifen in der Auswahlliste. Sie gilt für das 3D-Profil, die Routenleiste, die Karte, die Kopfzeile und die Anstiegsansicht. Standard bleibt die klassische AltGraph-Skala.

Jeder Streifen reicht von links nach rechts von einer steilen Abfahrt bis zu einer Wand (über 17 %). Die kleinen Zahlen darüber zeigen die Steigung (%) jeder Farbe:

| Schema | Farben | Stil |
|---|---|---|
| **AltGraph** (Standard) | <img src="art/schemes/altgraph.svg?v=2" width="330" alt="AltGraph" /> | Die klassische Skala |
| **Wahoo** | <img src="art/schemes/wahoo.svg?v=2" width="240" alt="Wahoo" /> | Wahoo-inspiriert: Grau, Grün, Gelb, Orange und Weinrot |
| **Viridis** | <img src="art/schemes/viridis.svg?v=2" width="270" alt="Viridis" /> | Farbenblindheitsfreundlich |
| **Magma** | <img src="art/schemes/magma.svg?v=2" width="270" alt="Magma" /> | Lava-Stil |
| **Turbo** | <img src="art/schemes/turbo.svg?v=2" width="270" alt="Turbo" /> | Lebendiger Regenbogen |
| **Cividis** | <img src="art/schemes/cividis.svg?v=2" width="270" alt="Cividis" /> | Farbenblindheitsfreundlich |
| **Alpenglow** | <img src="art/schemes/alpenglow.svg?v=2" width="270" alt="Alpenglow" /> | Alpensonnenuntergang |
| **Ozean zu Feuer** | <img src="art/schemes/ocean-fire.svg?v=2" width="270" alt="Ozean zu Feuer" /> | Kalte Abfahrten, warme Anstiege |
| **Gelände** | <img src="art/schemes/terrain.svg?v=2" width="270" alt="Gelände" /> | Wie eine physische Karte |
| **Neon** | <img src="art/schemes/neon.svg?v=2" width="270" alt="Neon" /> | Moderner Radcomputer-Look |
| **Bernstein-Mono** | <img src="art/schemes/amber.svg?v=2" width="270" alt="Bernstein-Mono" /> | Schlicht und elegant |

### Übersichtlichere Einstellungen

* Jeder Tab (Stil, 3D, 2D, VAM, Pro und Elite) ist in **einklappbare Gruppen** gegliedert: farbige Karten mit Symbol, Zusammenfassung ihrer Optionen und Pfeil. In allen sechs Sprachen verfügbar.
* Der helle Diagrammhintergrund befindet sich jetzt unter *Profilstile & Farben*.

### 3D-Kopfzeile und Karoo-Daten

* Acht weitere Karoo-Werte für die 3D-Kopfzeile: Anstieg, Steigung, normalisierte Leistung, Höhe, Geschwindigkeit, Distanz, W/kg und Durchschnittsleistung. Ohne Route stehen auch Leistung, Herzfrequenz und Trittfrequenz zur Wahl. Ohne Messwert wird „--“ angezeigt.
* Behoben: Die Durchschnittsgeschwindigkeit blieb bei 0. Sie nutzt jetzt einen eigenen Durchschnitt in Bewegung, wenn Karoo keinen liefert.
* Option, die Steigungen im 3D-Diagramm auf ganze Zahlen zu runden (standardmäßig aus, eine Dezimalstelle).
* Kopfzeile: Die Einheit überlappt den Titel nicht mehr, feine Trennlinien zwischen den Spalten, keine negativen Distanzbeschriftungen, große Zahlen überlappen mit XL/XXL-Schriften nicht mehr und neue XXL-Schriftgröße.

### Diagramme

* Automatische vertikale Achse mit Voreinstellungen, 5 % unterer Rand, schnellere Animation und Auswahl der vertikalen Überhöhung (x5 bis x40).
* Optionale Blocktrennlinien, Option zum Ausblenden der Höhenmarkierungslinien (der Text bleibt), optionales flaches 2D-Profil und pro Diagramm einstellbare Zoom-Tasten.
* Anstiegsansicht: Die Distanzbeschriftungen der X-Achse überlappen nicht mehr und die Schraffur der Gangwand ist sauberer.
* 2D-TV-Profil: Texte passen sich dem Platz an, ohne überzulaufen oder sich zu überlappen, der Titel „Anstiegsliste“ entfällt und Gipfelnamen werden platziert, sobald Platz ist.

### Taktischer Horizont (ohne Route)

* Korrekturen: nach 180°-Wenden auf derselben Straße, Kreisverkehre als Einbahnstraße behandelt, vorhergesagte Straße bei sehr kurzen Segmenten abgeschnitten (die 0 % voraus auf Geraden) und Ansicht bei 500 m hängengeblieben.
* Die prädiktive Distanz ist vom Zoom getrennt, mit Option, den Zoom an das Radar anzugleichen. Sie ist die Standardansicht, und ein Tipp auf das Diagramm wechselt zu kürzeren Distanzen und beginnt dann von vorn. Optionen von 1 bis 10 km sowie 15 und 20 km.
* Warnungen ohne Route, Verschiebe-Tasten, Bake bei 20 %, Straßennamen-Ersatz und die vorhergesagte Kartenlinie mit der gesamten prädiktiven Distanz.
* Nach Ende einer geladenen Route oder beim Verlassen auf einem Umweg fällt die Ansicht auf den Taktischen Horizont zurück, bis Sie die Route wieder aufnehmen.

### Routen

* **In Gegenrichtung gefahrene Route** (Karoo-Option): Distanzen, Anstieg und Anstiege werden nun korrekt zurückgesetzt.
* Fahrtdistanz von Karoo übernommen und Fortschritt bei Rundrouten zurückgesetzt.
* Kein ständiges Scrollen mit fester Bake und bessere Erkennung von Kreisverkehrsausfahrten und der Fortsetzung auf der Hauptstraße.

### 5-m-Gelände

<p align="center">
 <img src="art/terrain_5m_vs_30m.png?v=1" alt="Dieselbe 3 km lange Straße auf einem 30-m- und einem 5-m-Raster" width="900" />
</p>

**Dieselbe Straße mit zwei Rasterauflösungen.** Ein 3 km langer Schnitt des MDT05-Modells: Das 30-m-Raster (die übliche Standardauflösung) macht aus der Straße große Stufen und glättet kleine An- und Abstiege weg, während das 5-m-Raster dem realen Gelände folgt. Im 600-m-Detail weicht das 30-m-Raster um bis zu 1,7 m vom 5-m-Gelände ab, über den gesamten Schnitt im Mittel um 0,4 m (das 5-m-Raster ist die Referenz; gemessen wird also der Detailverlust bei 30 m, nicht die absolute Genauigkeit). Das 30-m-Raster der Abbildung wird aus denselben MDT05-Daten berechnet, es ändert sich also nur die Auflösung.

* Der Provinzindex ist enthalten und offline sichtbar; er umfasst jetzt auch Granada, Guadalajara, Huelva und Huesca.

---

## VERSION 3.0.29: TAKTISCHER HORIZONT, KARTE OHNE ROUTE UND 5-m-GELÄNDE IN GANZ SPANIEN

* **3D-Kopfzeile ohne Route**: Sie können jetzt aktuelle und durchschnittliche Geschwindigkeit wählen, zusätzlich zu Anstieg, Distanz, Höhe und Steigung. Die Optionen finden Sie unter **PRO > 3D-Kopfzeile ohne Route**.
* **Verbesserter Road Horizon**: zuverlässigere Erkennung der Straße unter dem Fahrer an Kreuzungen, bei verbundenen Straßen und in Bereichen mit wenigen Daten, mit Beibehaltung der aktuellen Straße und besserer Wiederherstellung außerhalb der Karte.
* **Vorhergesagte Kartenlinie**: Ohne geladene Route zeigt sie die vorhergesagte Straße nach Steigung eingefärbt. Sie lässt sich unter **PRO** ein- und ausschalten und mit weichem Farbverlauf nutzen.
* **Geladene Routen**: Sie funktionieren weiterhin als Navigation, mit Streckenverlauf, Anstiegen und Kartenüberlagerung.
* **5-m-Gelände**: verfügbar für 22 Provinzen: A Coruña, Albacete, Alicante, Almería, Asturien, Badajoz, Barcelona, Bizkaia, Burgos, Kantabrien, Castellón, Ceuta, Ciudad Real, Cuenca, Cáceres, Cádiz, Córdoba, Madrid, Murcia, Valencia, Álava und Ávila.

---

## VERSION 3.0.27: TAKTISCHER HORIZONT (ROAD HORIZON) UND 5-m-GELÄNDE FÜR SPANIEN
Die neuesten Versionen bringen die Vorschau der Strecke vor dir, wenn keine Route geladen ist, ein genaueres Gelände und die Werkzeuge, es zu verwalten.

### Taktischer Horizont (Road Horizon): Vorschau ohne Route

* Zeigt das Höhenprofil der Straße vor dir, wenn keine Route geladen ist, in der 3D-Ansicht und im Höhenradar. Er folgt der Straße, auf der du fährst, mit den Offline-Karten des Karoo und einem Geländemodell und zeichnet die nächsten Kilometer in den gewohnten Steigungsfarben.
* Nutzt dieselben Baken-Modi wie Routen: feste Bake bei 20 % des Fensters (20 % hinter dir, 80 % vor dir) oder bewegliche Bake mit Seitensprüngen. Das Blockraster bleibt an der Straße verankert, deshalb ändern sich Prozentwerte und Farben beim Fahren nicht.
* Kreuzungen: Ist der Weg unklar, zeichnet das Profil trotzdem weiter. Wähle die Regel: links, geradeaus, rechts; die Straße mit demselben Namen; oder die kleinste Abbiegung. Ein optionales „?“ zeigt, wo die Vermutung beginnt, und wenn du abbiegst, wird von selbst neu berechnet.
* Erkennt die Straße, auf der du bist, anhand deiner letzten Strecke, in welcher Richtung sie auch in den Kartendaten gezeichnet ist, und bevorzugt die nächstgelegene. Optionale Bevorzugung von Radwegen. Brücken und Tunnel werden flach gezeichnet, und Kreisverkehre nehmen die Ausfahrt, die deine Richtung fortsetzt.
* Klare Meldungen statt eines irreführenden flachen Profils: keine Offline-Karte, keine Straße erkannt oder keine Geländedaten.
* Kalibriert die Höhen mit dem Barometer, zeigt eine „Geländezuverlässigkeit“ an und kann kleine Korrekturen aus deinen eigenen Fahrten lernen.
* Optionen im **PRO-Tab** (Karte Taktischer Horizont): Horizont-Zoom (in 500-m-Schritten bis 30 km), Größe der Unterblöcke (50, 100, 250 oder 500 m), Geländeglättung, Richtung im Stand, wo er angezeigt wird (Radar, 3D oder beides), Warnung bei starkem Anstieg, maximale Steigung und eine Zurücksetzen-Schaltfläche. Jede Option hat eine kurze Beschreibung und folgt der metrischen oder imperialen Einstellung.
* Gilt nur für freie Fahrten: Mit geladener Route funktioniert alles wie bisher.

### 5-m-Gelände nach Provinz (Spanien)

* Optionales Gelände mit 5 m Auflösung aus dem **MDT05** des Instituto Geográfico Nacional (CNIG), das provinzweise über den PRO-Tab installiert wird. Die Auswahl erscheint, wenn die Spanien-Karte (`spain.map`) in den Offline-Karten des Karoo liegt.
* Jetzt verfügbar: Alicante, Almería, Murcia und Valencia. Weitere Provinzen kommen nach und nach hinzu. Du kannst eine Provinz jederzeit löschen, um Platz zu schaffen, und wo keine installiert ist, wird das 30-m-Gelände verwendet.
* In Tests mit rund 58 km aufgezeichneter Fahrten um Alicante sank der typische Fehler des vorhergesagten Höhenunterschieds auf den nächsten 500 m von etwa 2,3 m auf unter 1 m. In anderen Gebieten können die Ergebnisse abweichen.
* Geländedaten: Obra derivada de MDT05 CC-BY 4.0 scne.es (Instituto Geográfico Nacional).

### Geländeverwaltung

* Das 30-m-Gelände wird per WLAN (und, wenn du es erlaubst, über mobile Daten) für das Gebiet um dich herum geladen, mit einem Radius von 10 bis 210 km. Die Schaltfläche „Gelände jetzt laden“ wird grün, wenn alles da ist.
* Lösche das heruntergeladene Gelände mit einer Schaltfläche, oder lass AltGraph das nicht mehr genutzte Gelände nach 30, 60, 90 oder 180 Tagen löschen.
* Das Gelände liegt im eigenen Ordner von AltGraph und braucht daher keine Speicherberechtigung.

### Zoom und Bedienung

* Hinein- und Herauszoomen gibt es als Zusatzaktionen des Karoo, für Fernbedienungen, die sie auslösen können (der Karoo hält seine eigenen Tasten für den Seitenwechsel frei).
* Das Höhenradar folgt immer dem Kartenzoom, und das Globale 3D kann optional dem Radarzoom folgen.
* Optionaler Zoom nach Geschwindigkeit für geladene Routen: von 250 m bei niedriger Geschwindigkeit bis 5 km bei hoher Geschwindigkeit.

### Test mit einer aufgezeichneten Fahrt

* Eine Schaltfläche im PRO-Tab spielt eine GPX-Datei ab und zeigt, wie viel der vorhergesagten Straße und Höhen mit der echten Fahrt übereinstimmt.

---

## VERSION 3.0: EVOLUTION

Version 3.0 macht AltGraph einfacher einzustellen, bei Sonne besser lesbar und unterwegs nützlicher.

* **Einstellungsvorlagen** (Reiter Stil): Berg, Flach und Gravel, Rennen und Aufgeräumt wenden mehrere visuelle Optionen auf einmal an. Die gewählte Vorlage bleibt markiert, bis du etwas änderst. Sie berühren nie FTP, Gewicht, Lizenz, Sprachansagen oder Übersetzung. Enthält „Visuelle Einstellungen zurücksetzen“.
* **Weißer Hintergrund und Poster-Stil**: Diagramme mit weißem Hintergrund und ein Poster-Stil (schwarzer Körper, goldene Blocklinien, seitliche Skalenleiste); Zoom-Tasten und Texte der Anstiegsansicht an den hellen Modus angepasst.
* **An den sichtbaren Abschnitt angepasste vertikale Skala** (optional): Das Profil passt sich den sichtbaren Höhen an (3-Punkte-Median, Luft nach oben, Meeresspiegel-Regel, Hysterese) und zeigt die vertikale Überhöhung (z. B. `14x`).
* **Filter für Sehenswürdigkeiten**: Ein Hauptschalter öffnet die Liste der Hammerhead-Typen (Verpflegungsstation, Geldautomat, Bar, Café, Aussichtspunkt, Wasser, Weingut …). Gefiltert wird nach dem echten Typ des Punkts, nicht nach dem Namen.
* **Nächste Versorgung** (optional): Entfernung zum nächsten Wasser-, Versorgungs-, Essens-, Café-, Laden-, Tankstellen- oder Bar-Punkt deiner Route.
* **Voraussichtliche Ankunftszeit und Steigrate** (optional): Ankunft aus deiner durchschnittlichen Fahrgeschwindigkeit berechnet, und Höhenmeter pro Stunde.
* **Anstiegsansicht**: optionale Schwierigkeitsnote (ähnlich dem Fiets-Index) und eine Sprachzusammenfassung am Gipfel mit deiner Zeit, der durchschnittlichen Steigung und der VAM.
* **Höhenradar**: respektiert die abgerundeten Ecken des Karoo, der linke Streifen wird mit der gefahrenen Route gefüllt, der gefahrene Abschnitt wird samt seinen Prozenten abgedunkelt, das % bleibt sichtbar, auch wenn ein Abschnitt länger als der Bildschirm ist, und die maximale Steigung steht dort, wo sie auftritt.
* **Flexiblerer 3D-Kopfbereich**: Routenname und Steigungen (aktuell, Durchschnitt und Maximum) sind getrennte Schalter; optionale Skalenleiste, optional schwarzer Steigungstext auf Gelb und Orange und Serpentinenlinien, die auf weißem Hintergrund lesbar sind.
* **Details**: kleinere, abgerundete, ausgerichtete Zoom- und Seitenwechsel-Tasten; keine „OASIS“-Schilder; durchgehende Blocktrennlinien.
* **Zuverlässigere gesammelte Höhenmeter**: Die Höhenmeter für Meilensteine und Sprachzusammenfassung filtern Rauschen und langsame Drift des Barometers (ein Anstieg zählt erst ab 2 m).
* **Metrische oder imperiale Einheiten** (Reiter Stil): Die Texte der Diagramme, des Radars, der Anstiegsansicht, des TV-2D-Profils und des Einstellungspanels wechseln zu Fuß und Meilen. Auch die Sprachansagen folgen den gewählten Einheiten.
* **Optionale Legende der Blockskala**: Der Text „Jeder Block = X / Jeder Unterblock = Y“ unter dem 3D-Diagramm lässt sich ausblenden, und das Profil gewinnt diesen Platz (die Vorlage Aufgeräumt blendet ihn aus).

---

## VERSION 2.8: ANPASSBARE BAKE, ANTRIEB UND EMPFOHLENER GANG

* **Fahrer-Bake im globalen 3D**: exakte Positionierung nach Distanz (ohne Versatz) sowie Größe, Form (Kreis, Raute, Pfeil) und Farbe im Einstellungsmenü.
* **Empfohlener Gang**: berechnet aus der Steigung an Ihrer exakten Streckenposition und Ihrem **Antrieb** (Kettenblätter und Kassette im 3D-Tab einstellbar). Der Anstiegs-Viewer zeigt „Rec. ⚙ XxY“ anhand der Durchschnittssteigung.
* **Neues KGhost-Radfahrer-Symbol**: weiß mit schwarzem Innenrand für den virtuellen Rivalen, rote Füllung mit kräftig rotem Rand für den Fahrer; schmalerer, kürzerer Pfeil.
* **Neue Standardwerte**: TV-2D-Rotation und Anstiegshervorhebung aktiv; Leistungsbalken, isometrischer Perspektivbalken, Energiebalken und Strava-Segmente deaktiviert.
* Bezeichnung „Trainingszonen-Balken“ in alle 6 Sprachen übersetzt.
* **Verhalten des Markers im 3D**: Wähle zwischen festem Marker (bei 20 %, das Diagramm scrollt; Standard) oder bewegtem Marker mit Seitensprung. Die Blöcke sind an der Strecke verankert, sodass sich Prozentwerte und Farben beim Fahren nicht mehr ändern.
* **Streckendistanz**: Gesamt- und Restdistanz im 3D-Diagramm. Wird der empfohlene Gang ausgeblendet, rutscht das Profil nach unten und wird höher.
* **Übersichtlicheres Profil (optional)**: fasst benachbarte Blöcke gleicher Farbe zusammen (Aus / Auto je nach Zoom / Immer) und blendet Prozentwerte in einem Bereich aus (z. B. -2 bis 2).
* **Steigungsbeschriftung „Sauber“ (optional)**: hohe weiße Zahl ohne Rahmen, mit feinem Außenrand und Schatten sowie einem kleinen % wie ein Gradzeichen. Nutzt deine Schriftart und gilt für Global 3D und den Anstiegs-Viewer.
* **3D-Verbesserungen**: Steigungsbeschriftungen liegen über der Schattierung des gefahrenen Abschnitts, die Beschriftung wächst mit dem Zoom, das Lineal zeigt bei hohem Zoom die Distanzen der Unterblöcke, und Kehren haben eine kleine vertikale Linie im Diagramm.
* **Karte**: Die Steigungsüberlagerung und ihre Glättung werden beim Ändern der Einstellung neu gezeichnet.
* **Version 2.9.2**: Der empfohlene Gang nutzt die tatsächliche Steigung direkt vor dem Fahrer (kein Versatz zu den Blöcken); ohne Kopfzeile rutscht die Gang-Anzeige unter den Zoom und das Diagramm wird tiefer und höher; „Route/Übrig“ ist größer, unter der Höhenlinie und in deiner Schriftart; Prozentwerte bereits gefahrener Blöcke werden abgedunkelt; neue Option, benachbarte Blöcke innerhalb einer Steigungsspanne zusammenzufassen (0 = aus, der Block nutzt den Mittelwert und dessen Farbe).
* **Version 2.9.3**: empfohlener Gang nach Belastung (Zielkadenz: Anstiege 70-85, flach 85-95, Abfahrten 90-100 U/min; Geschwindigkeit aus FTP, Gewicht und Herzfrequenz geschätzt); Gesamt- und Resthöhenmeter neben „Route/Übrig“, wahlweise links oder rechts; der Prozentwert jedes Blocks passt immer ins Profil; Gang-Anzeige auch im Querformat unter dem Zoom, mit tieferem Diagramm.
* **Version 2.9.4**: Zoom- und Seitenwechsel-Tasten im globalen 3D-Diagramm repariert (die Seitentasten verdeckten den Zoom); kleinere Seitentasten in der Größe des sichtbaren Kreises; sofortiges Neuzeichnen bei jedem Tastendruck.
* **Version 2.9.5**: Die Höhenmeter neben „Route/Übrig“ sind jetzt optional (standardmäßig aus) und die Daten rücken in die Zeile der Zoom-Tasten; das Lineal zeigt mehr Nachkommastellen (9,95 km); zweimal befahrene Straßen werden auf der Karte getrennt dargestellt (Hin- und Rückweg, je auf einer Seite).
* **Version 2.9.6**: Die Zoom-Tasten wandern nach oben, sobald „Daten in der Kopfzeile anzeigen“ aus ist, auch wenn „Maximale Steigung anzeigen“ noch aktiv ist.
* **Version 2.9.7**: Anstiegsalarm (ein Banner während der Fahrt 400 m vor jedem Anstieg mit Name, Länge, Steigung und Kategorie), dunkles und helles Panel mit Sonne/Mond-Schalter, eine gemeinsame FTP-Einstellung für die ganze App und übersichtlichere Einstellungen. Die unfertige Virtual-Pacer-Option wurde entfernt.
* **Versionen 2.9.8 bis 2.9.10**: bessere Lesbarkeit bei Sonne im **TV-2D-Profil**: verbleibende Linie in kontrastreichem Weiß, auf die Profilhöhe gekürzte senkrechte Fahrerlinie, absolvierte und verbleibende Höhenmeter, intelligente Platzierung der verbleibenden km-/Höhenmeter-Beschriftungen und Anstiegsliste mit ✓-Markierung.
* **Version 2.9.11**: Die Anstiegsliste rutscht im Hochformat nach unten und klebt nicht mehr am Titel.
* **Versionen 2.9.13 bis 2.9.16** (Fehlerbehebungen): Bei Hin- und Rückfahrten auf derselben Straße wird der Abschnitt gewählt, der zur Fahrtrichtung passt (kein Sprung mehr auf den Rückweg, solange du noch bergauf fährst, und das Profil läuft nicht mehr rückwärts); beim Laden einer anderen Route bleiben keine Anstiege oder Kartenlinien der vorherigen Route zurück; im TV-2D-Profil (Hochformat) werden die horizontalen km-/Höhenmeter-Beschriftungen an beiden Enden begrenzt und die Minikarte nutzt die volle Breite, wenn es keine Anstiege gibt.
* **Version 2.9.17**: neue Option **weißer Diagrammhintergrund**; horizontale km-/Höhenmeter-Beschriftungen im TV-2D-Profil (Hochformat); Layout-Korrekturen im Panel in allen Sprachen; gewählte Schriftart und -größe gelten für das gesamte 3D-Profil; gerichtete Geländeschattierung.
* **Version 2.9.18**: neue Option **vertikale Skala an den sichtbaren Abschnitt angepasst** (3D-Profil, standardmäßig aus): Die Geländeform bleibt bei kurzen Zoomstufen sichtbar. Sie ist optional, weil bei manchen Zoomstufen eine Steigung von 1,5 % wie ein Gebirgspass aussehen kann.
* **Version 2.9.19**: neuer Stil **Poster** für den weißen Hintergrund (schwarzer Körper, goldene Blocklinien und weiße Steigungszahlen); Zoom-Tasten und Texte der Anstiegsansicht an den hellen Modus angepasst; der bereits gefahrene Abschnitt wird im Stil Klassisch abgedunkelt und im Stil Poster aufgehellt; im 3D-Kopfbereich sind Routenname und Steigungen (aktuell, Durchschnitt und Maximum) getrennte Schalter; im 2D-Profil werden verbleibende Werte ohne Minuszeichen angezeigt.
* **Version 2.9.20**: Feinschliff des Poster-Stils: durchgehende Blocktrennlinien in allen Modi; kleinere, abgerundete, halbtransparente Zoom-Tasten mit zentrierten Symbolen; Seitenwechsel-Tasten auf Höhe der Zoom-Tasten; der Routenname passt die Position von Zoom, Zahnrad und Seitenwechsel-Tasten an.
* **Version 2.9.21**: Skalenleiste am Rand im Poster-Stil; Windpfeile weiter vom Band entfernt; der Gipfelmarker ersetzt die Höhenangabe des Blocks, wenn beide zusammenfallen; Steigungsbeschriftungen im klassischen weißen Modus mit weißer Füllung, schwarzem Rand und dunklem Schatten.
* **Version 2.9.22**: Verfeinerungen der angepassten Achse: Der Gipfel liegt immer im Diagramm, Meeresspiegel-Regel, 20 % Hysterese, einstellbare Konstanten und ein **Überhöhungs-Label** (z. B. `14x`); flache Blockfüllung (ohne Schleier) im klassischen weißen Hintergrund; keine „OASIS“-Schilder im Anstiegsprofil.
* **Version 2.9.23**: Die angepasste Achse nutzt einen Medianfilter und lässt oben Luft (die Daten belegen 70 % der Höhe, vertikaler Faktor 15, Minimum 30 m); **schwarzer Steigungstext auf Gelb und Orange** (optional); optionale **Skalenleiste** für das 3D-Routendiagramm und das Anstiegsprofil (standardmäßig an); Serpentinenlinien sind auf weißem Hintergrund schwarz mit weißem Rand; **Filter für Sehenswürdigkeiten** mit Hauptschalter, der die Liste der Hammerhead-Typen öffnet (Verpflegungsstation, Geldautomat, Bar, Café, Aussichtspunkt, Wasser, Weingut …).

---

## VERSION 2.3: UNTERGRUND-SPRACHANSAGEN (SCHOTTER / TRAIL / ASPHALT) & STIMMEN-AUSWAHL

In Version 2.3 erweitert AltGraph die Fähigkeiten des **Voice Copilot** um intelligente Geländebodenerkennung und akustische Personalisierung:

* **Sprachansagen bei Untergrundwechsel (Schotter / Trail / Asphalt)**:
  * Erkennt Streckenabschnittswechsel über Wegpunkte/POIs (`gravel`, `grava`, `ripio`, `sterrato`, `kies`, `trail`, `sendero`, `mtb`, `singletrack`, `asfalto`, `asphalt`, `road`, `paved`).
  * Frühzeitige Sprachansage bei Einfahrt in den Abschnitt mit Untergrundart und exakter Abschnittslänge bis zum nächsten Wechsel. Beispiel: *"Einfahrt in Schotter-Abschnitt, für 2,4 Kilometer"* oder *"Einfahrt in Trail-Abschnitt, für 800 Meter"*.
  * Separater Schalter in den Einstellungen unter **ELITE > Sprachansagen-Kopilot**.
* **Auswahl Weibliche / Männliche Stimme**:
  * Wählen Sie in den Einstellungen zwischen weiblicher und männlicher Stimmlage für eine optimale Sprachausgabe.
* **Verbesserte Präzision & Timing**:
  * Exakte Auslösung der Gipfelwarnungen (500m und 100m) in Echtzeit ohne Verzögerung.
  * Korrektur der Überholansagen für den virtuellen Rivalen (Ghost).
  * Vollständige Sprachunterstützung in allen 6 Sprachen (Deutsch, Englisch, Spanisch, Französisch, Italienisch, Portugiesisch).

---

## VERSION 2.2: PROFESSIONELLER SPRACHANSAGEN-KOPILOT (BLUETOOTH-AUDIO)

> [!NOTE]
> **Audio-Anforderung bei Karoo 2 und Karoo 3**: Der interne Lautsprecher/Summer von Hammerhead Karoo-Geräten ist hardwareseitig ausschließlich für Systemtöne (Radar- und Navigationspieptöne) mit fester Lautstärke ausgelegt. Um die menschlichen Sprachansagen (Text-to-Speech) des Kopiloten zu hören, ist **ein Bluetooth-Audiogerät erforderlich** (Kopfhörer, Knochenschall-Kopfhörer wie Shokz oder ein kompakter Bluetooth-Lenkerlautsprecher). Erst bei verbundener Bluetooth-Verbindung aktiviert das Karoo-System den Medienlautstärkeregler.

In Version 2.2 führt AltGraph ein umfassendes **Sprachansagensystem (Voice Copilot)** im Hintergrund über Bluetooth ein, konfigurierbar im **ELITE**-Menü:

* **Pässe- und Gipfelansagen**:
  * Sprachansage bei Annäherung an den Passbeginn mit Passname, Länge, Durchschnittssteigung und offizieller Kategorie.
  * Kilometerfortschritt am Pass: Audioansage jedes bewältigten Kilometers inklusive aktueller Steigung.
  * Zweistufige Gipfelansage: Vorwarnung bei 500 Metern und finale Ansage bei 100 Metern vor der Passhöhe.
* **Warnung vor steileren Abschnitten (Slope Ahead)**:
  * Analysiert die bevorstehende Strecke und warnt im Voraus, wenn der kommende Abschnitt den gewählten Steigungsschwellenwert übersteigt (wählbar zwischen 6%, 7%, 8%, 9%, 10% oder 12%). Beispiel: *"Anstieg wird steiler: nächste 500 Meter bei 10.4 Prozent im Schnitt."*
* **Erkennung von Flachstücken und Erholungsabschnitten**:
  * Meldet, wenn ein Steilstück abflacht, um rechtzeitig Erholungsphasen und Trittfrequenzwechsel anzukündigen.
* **Extremrampen und Steilwände**:
  * Frühzeitige Warnung vor Steigungen von 15% oder mehr zum rechtzeitigen Schalten.
* **Serpentinen (Apex Cues)**:
  * Sprachansagen vor engen Spitzkehren mit starkem Neigungswechsel.
* **Höhenmeter-Meilensteine**:
  * Audiobenachrichtigung beim Erreichen runder Höhenmeter-Etappen (alle 250m oder 500m) mit Ansage der aktuellen Meereshöhe.
* **Regelmäßige Fahrtzusammenfassung**:
  * Konfigurierbare periodische Sprachansage (alle 3, 5, 10, 15 oder 20 km) zu Gesamtdistanz, Durchschnittsgeschwindigkeit und absolvierten Höhenmetern.
* **Warnung bei zu niedriger Trittfrequenz am Berg**:
  * Proaktiver Warnhinweis, wenn die Trittfrequenz an Rampen mit über 8% Steigung unter 60 U/min fällt.
* **Warnung bei kritischem W'bal-Füllstand**:
  * Dringender Audiohinweis, sobald der anaerobe Energiespeicher unter 20% fällt.
* **KGhost-Rivalen-Pacing**:
  * Regelmäßige Audioansagen zu Vorsprung und Rückstand (Distanz und Zeit) gegenüber dem virtuellen Rivalen (Ghost), konfigurierbar alle 500m, 1 km, 2 km oder 5 km.
  * Sofortige Ansage bei Führungswechsel oder Überholung.
* **Wasserstellen (POIs)**:
  * Audiohinweis bei weniger als 150 Metern Entfernung zu Brunnen oder Wasserstellen auf der Route.
* **Akustische Klangtreue und Intelligente Audio-Architektur**:
  * Aufmerksamkeitston vor Ansage (Pre-Chime): aktiviert Bluetooth-Kopfhörer rechtzeitig durch einen kurzen Signalton, damit der Satzbeginn nicht abgeschnitten wird.
  * Ausgewogenes Sprechtempo (0.95x) für einwandfreie Sprachverständlichkeit bei Windgeräuschen.
  * Native TextToSpeech-Engine mit automatischer Musikabsenkung (Audio Ducking) und dynamisch priorisierter Warteschlange.

---

## VERSION 1.1.0 ELITE: BENUTZERDEFINIERTE BERGPÄSSE (POIs)

Das meisterwartete Feature für Radsport und Granfondos: **präzise festlegen, welche Anstiege echte Pässe sind, und verhindern, dass automatische Algorithmen Pässe durch Flachstücke oder Wellen in zwei Teile zerlegen**.

### Wie funktioniert es?
1. **Erkennung über POIs auf der Route (Komoot, Strava, RideWithGPS oder Karoo Dashboard)**:
 - Startpunkt: `START: PassName` oder `INICIO: PassName` (z. B. `START: Grossglockner`).
 - Gipfelpunkt: `SUMMIT: PassName` oder `CIMA: PassName` (z. B. `SUMMIT: Grossglockner`).
 - *Oder nur Gipfel*: Wird nur `SUMMIT: Stilfser Joch` markiert, ermittelt AltGraph automatisch den natürlichen Talbeginn.
2. **Offizielle & Überschriebene Einstufung**:
 - **Automatisch nach Vuelta / APM**: AltGraph ermittelt Distanz, Höhenmeter, Durchschnittssteigung und vergibt die offizielle Kategorie (4., 3., 2., 1. Kategorie oder HC).
 - **Manuelle Zwangskategorie**: Hänge die Kategorie in eckigen Klammern an (z. B. `SUMMIT: Grossglockner [HC]`, `[1C]` oder `[2C]`) und das System übernimmt sie direkt.
3. **Voller Vorrang**:
 - Benutzerdefinierte Pässe **ersetzen und überschreiben automatisch erkannte Steigungen**, schließen Flachstücke ein und zeigen den echten Namen im **Pass-Viewer**, im **TV-Profil 2D** und in der **Routenleiste**.
4. **Routenspeicher & Globaler GPS-Passkatalog (Dashboard-Stil)**:
 - **Auf Routenebene**: Der Pass wird für die aktive Route gespeichert und bei zukünftigen Fahrten sofort wiederhergestellt, selbst wenn die ursprünglichen POIs nicht mehr in der Datei enthalten sind.
 - **Im globalen GPS-Katalog**: Gespeichert mit exakten GPS-Koordinaten von Start und Gipfel. Jede andere Route, die dieselben Koordinaten durchfährt, erkennt und aktiviert den Pass automatisch!
5. **Überarbeitete Fahrer-Icons**:
 - Neue aerodynamische Zeitfahr- / Triathlon-Vektorfahrer, vergrößert für maximale Lesbarkeit in der Warnleiste.

## NEUE INTEGRATION: KGHOST-WIDGET IM HÖHENPROFIL-RADAR (v1.0.85 ELITE)

In den Radar-Elite-Funktionen kann jetzt der **[KGhost](https://github.com/lockevod/KGhost)-Abstand** aktiviert werden, wodurch ein Echtzeit-Duell gegen den virtuellen Ghost-Fahrer direkt in der Alarmleiste des Radars angezeigt wird:
- **Professionelle Doppel-Fahrer-Darstellung**: Echter Fahrer in Bordeaux-Rot und Ghost-Fahrer in metallischem Hellgrau mit dezentem Schatten, verbunden durch einen dynamischen Pfeil, der auf den Führenden zeigt.
- **Taktische Echtzeit-Positionierung**: Wer führt, fährt optisch vorne (rechts im Querformat, oben im Hochformat).
- **Live-Leistungsmetriken**: Präziser Abstand in Zeit und Distanz in Echtzeit (z. B. `+4:46 / +3.7 km`).
- **Intelligente Alternanz**: Sanfter 4-Sekunden-Wechsel zwischen dem Ghost-Widget und den taktischen Steigungswarnungen.
- **Besonderer Dank & Zusammenarbeit**: Dieses Feature entstand durch die enge Zusammenarbeit zwischen **AltGraph** und der [**KGhost**](https://github.com/lockevod/KGhost)-App für Hammerhead Karoo. Die Nutzung erfordert die installierte [**KGhost**](https://github.com/lockevod/KGhost)-App, deren Entwicklerteam wir herzlich für die Kooperation danken.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_kghost_settings.png" width="230" alt="KGhost Gap Einstellung in Radar Elite" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_kghost_radar.png" width="230" alt="KGhost Widget im Höhenprofil-Radar" />
</p>

## VERSION 1.0.78: TV-PROFIL 2D (ELITE)

- **TV-Profil 2D (ELITE-Neuheit)**: Neues visuelles Datenfeld, das die Höhenprofile großer Radsport-Übertragungen (Tour de France, Giro d'Italia, Vuelta a España) nachempfindet. Es zeichnet die Silhouette der Etappe und füllt den gefahrenen Bereich in Echtzeit mit der gewählten Neonfarbe (**Tour-Gelb**, **Giro-Rosa**, **Vuelta-Rot**, Klassiker-Grün, Cyan oder Reinweiß).
- **Passerkennung & zentrierte Anstiegsliste**: Kontrastreiche hellgraue Schattierung von Pässen auf Profil und Routen-Minimap, ergänzt durch eine zentrierte Aufschlüsselung von Kategorien, Distanzen und Durchschnittssteigungen.
- **90°-Querformat-Drehung**: Exklusiver Schalter im Elite-Menü zur 90°-Drehung des Graphen für maximale Bildschirmbreite auf dem Karoo.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/rutapuritoTV.png" width="500" alt="TV-Profil Weiß" />
</p>
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv.png" width="250" alt="TV-Profil Gelb" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv1.png" width="250" alt="TV-Profil Rosa" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltvve.png" width="250" alt="TV-Profil Rot" />
</p>

## VERSION 1.0.44: DYNAMISCHES PACING & FLÜSSIGE VERLÄUFE

- **Power Guide / Pacing (ELITE-Neuheit)**: Intelligente Pacing-Führung im Altimetrie-Radar. Basierend auf deiner FTP berechnet Altgraph in Echtzeit die idealen Wattwerte für jeden Abschnitt des Anstiegs (` ZIEL: 240W` oder ` DRÜCKEN: 300W`). Dein sportlicher Leiter am Lenker!
- **Flüssige Verläufe (ELITE-Neuheit)**: Sanfte visuelle Übergänge zwischen Steigungsblöcken im Höhenradar.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_smooth_gradients_v2.png" width="400" alt="Flüssige Verläufe" /></p>

## VERSION 1.0.43: GELÄNDETEXTUREN (GRAVEL/MTB)

- **Oberflächentexturen (ELITE-Neuheit)**: Dynamische Texturmuster für Schotter (Gravel) und Trails direkt auf dem 3D-Band.

## STABILITÄT, AUFLÖSUNG & TRACKING (v1.0.10 - v1.0.40)

- **Einstellbare Radar-Auflösung**: Manuelle Festlegung auf **20m, 50m, 100m, 150m, 300m, 500m oder 1km**.
- **Robuste GPS-Interpolation**: Verhindert Sprünge zu km 0 bei Neuberechnungen.
- **Vollständige Übersetzungen**: 100% nativ in Deutsch, Englisch, Spanisch, Französisch, Italienisch und Portugiesisch.

## VERSION 1.0.9: STEIGUNGSZONEN-HISTOGRAMM ELITE

- **Steigungszonen (Histogramm %)**: Prozentuale Verteilung von Distanz und Fahrzeit über 8 Steigungsklassen.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_gradient_zones.png" width="300" alt="Steigungszonen" /></p>

## VERSION 1.0.5: DYNAMISCHE SKALA & FARBLINIE

| Farbige Route | Steile Rampen im Detail | Einzelne Passansicht |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors.png" width="220" alt="Route 1" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_2.png" width="220" alt="Route 2" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_3.png" width="220" alt="Pass" /> |

## VERSION 1.0.0: ALTIMETRIE-RADAR & PRO-MODUS

### Altimetrie-Radar (3D-Kartenüberlagerung)
Legt das vorausschauende Höhenprofil direkt über deine Karoo-Navigationskarte.
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_radar_altimetrico.png" width="400" alt="Altimetrie-Radar" />
</p>

## Echte Screenshots auf dem Karoo 3

| Stil-Einstellungen | Datenfeld-Auswahl | Komplettes Dashboard |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_settings_estilo.png" width="220" alt="Stil" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_data_selection.png" width="220" alt="Auswahl" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_dashboard_completo.png" width="220" alt="Dashboard" /> |

| 3D-Altimetrie (200m) | 3D-Altimetrie (1km) | 3D-Altimetrie (10km) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile.png" width="220" alt="3D 200m" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_1km.png" width="220" alt="3D 1km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_10km.png" width="220" alt="3D 10km" /> |

| 3D-Altimetrie (20km) | 3D-Altimetrie (200km) | Pass-Viewer (3. Kat.) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_20km.png" width="220" alt="3D 20km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_200km.png" width="220" alt="3D 200km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer.png" width="220" alt="Pass 3. Kat." /> |

| Pass-Viewer (HC) | Pass-Viewer (Isometrisch) | Isometrisches GPS (Global) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_especial.png" width="220" alt="Pass HC" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_iso.png" width="220" alt="Pass Iso" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_gps.png" width="220" alt="GPS Iso" /> |

---

## Suite von 6 Revolutionären Altimetriemodellen
1. ** Klassisch 3D**: Elegantes 3D-Relief, sanfte 0–15%-Monochromtönung und scharfe Schilder.
2. ** Isometrischer Horizont**: Cockpit-Perspektive mit dynamisch geneigtem Lichtstrahl.
3. ** Taktische Oasen & Mauern**: Markierte Erholungsflachstücke (` OASIS`) und Rampenwarnungen (` MAUER`).
4. ** Kraftfeld & Ermüdung**: Gravitationslinien und schwebendes VAM-Führungstempo.
5. ** Obsidian-Monolith**: Dunkler Facettenkristall mit leuchtendem Plasmakern.
6. ** Globale Isometrische Karte**: Aus echten GPS-Koordinaten berechnetes 3D-Drahtgitter.

### Steigungsskala mit Hoher Sichtbarkeit

| Steigung | Farbe | Farbton | Fahrgefühl / Gelände |
| :--- | :---: | :--- | :--- |
| **≤ -10.0%** | | Dunkles Marineblau | Sehr steile Abfahrt |
| **-10.0% bis -5.0%** | | Dunkelblau | Mäßig steile Abfahrt |
| **-5.0% bis -2.0%** | | Mittelblau | Leichte Abfahrt |
| **-2.0% bis < 0.0%** | | Hellblau | Falsche Ebene bergab |
| **0.0% bis 3.0%** | | Waldgrün | Flach / Falsche Ebene bergauf |
| **3.0% bis 5.0%** | | Kräftiges Gelb | Mäßiger Anstieg |
| **5.0% bis 8.0%** | | Intensives Orange | Fordernder Anstieg |
| **8.0% bis 10.0%** | | Ziegelorange | Harte Rampe |
| **10.0% bis 13.0%** | | Intensives Rot | Steile Mauer |
| **13.0% bis 17.0%** | | Dunkles Granatrot | Extrem steile Wand |
| **> 17.0%** | | Pechschwarz | Extreme Steigung (>17%) |

### Zero-Allocation-Architektur für Karoo 3
* Speicherallokationsfreies Rendering: Null Unterbrechungen durch den Garbage Collector (GC).
* Wiederverwendung von Bitmap- und Canvas-Puffern in Echtzeit.

---

## ALTGRAPH vs. Nativer Karoo Climber
ALTGRAPH ergänzt den Climber durch eine **umfassende grafische Perspektive**:
- **Kontinuierliches 50m-Rollen**: Das Profil gleitet im Rhythmus deiner Trittfrequenz ohne ruckartige Balkensprünge.
- **6 Visuelle Modelle**: Maßgeschneidertes Erlebnis für jeden Fahrstil.
- **Sofortiger Touch-Zoom**: Wechsel zwischen 200m, 1km, 10km, 20km und 50km durch einfaches Antippen.
- **Ermüdungsgrad (GF)**: Wissenschaftliche Pass-Schwierigkeit nach APM-Kriterien.

---

## Installation auf Karoo 2 und Karoo 3
Basiert auf dem offiziellen `karoo-ext` SDK, erfordert **kein Root** und ist 100% sicher.

**Per Sideloading (Empfohlen für Karoo 3):**
1. Lade `app-release.apk` aus den [GitHub Releases](https://github.com/DAVOE75/ALTGRAPH/releases) herunter.
2. Übertrage die APK über die offizielle **Hammerhead Companion** App auf dein Karoo.
3. Nach der Installation prüft ALTGRAPH künftige Updates automatisch.

**Per ADB (Erweitert):**
1. Aktiviere Entwickleroptionen und USB-Debugging auf dem Karoo.
2. Verbinde das Gerät mit dem PC und führe aus: `adb install -r app-release.apk`

---

#### Schriftarten

Saira und Oswald sind unter der [SIL Open Font License 1.1](app/src/main/assets/fonts/OFL-Saira-Oswald.txt) enthalten (Copyright 2020 The Saira Project Authors, Copyright 2016 The Oswald Project Authors). Sie werden unverändert als mitgelieferte Schriftdateien verwendet; der Lizenztext wird mit der App ausgeliefert.

#### Lizenz

Copyright © 2026 David García Pascual. **Alle Rechte vorbehalten.** Code und Assets von ALTGRAPH sind das Originalwerk des Autors und werden nur zur Einsicht veröffentlicht. Kopieren, Ändern, Weiterverbreiten oder Wiederverwenden in anderen Projekten ist ohne vorherige schriftliche Genehmigung nicht gestattet. Siehe [LICENSE](LICENSE). Die ELITE-Funktionen sind derzeit kostenlos und werden künftig kostenpflichtig (Abo).

---

## Projekt unterstützen

Wenn dir ALTGRAPH gefällt und du die Weiterentwicklung unterstützen möchtest:

<div align="center">
 <a href="https://buymeacoffee.com/hesiox" target="_blank">
 <img src="https://img.shields.io/badge/_Spendier_einen_Kaffee-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black" alt="Spendier einen Kaffee" />
 </a>
</div>
