<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="Logo ALTGRAPH" width="150" />
</p>
# ALTGRAPH (v3.0 EVOLUTION)
<p>Leggi in: <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README.md"> English</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_es.md"> Español</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_fr.md"> Français</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_it.md"> Italiano</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_de.md"> Deutsch</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_pt.md"> Português</a></p>

**ALTGRAPH** è un'estensione professionale per l'altimetria e le prestazioni ciclistiche di ultima generazione per i ciclocomputer **Hammerhead Karoo** (Karoo 2 e Karoo 3), sviluppata da **hesiOX** utilizando l'SDK ufficiale `karoo-ext`.
Rivoluziona il concetto tradizionale di altimetria ciclistica integrando una **Suite di 7 Modelli di Visualizzazione Altimetrica 3D**, telemetria biomeccanica, analisi metabolica e avvisi vocali in tempo reale.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="Logo ALTGRAPH" width="350" />
</p>

## VERSIONE 3.0.55: MODALITÀ SALITA, NUOVI FONT E STRATEGA MIGLIORATO

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055.png" alt="Climb mode" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055_b.png" alt="Climb mode on a steeper block" width="270" />
</p>

- **Modalità salita** (Stratega e Clinometro): all'inizio di una salita i colori seguono la pendenza del blocco attivo, con lampo e segnale acustico d'ingresso, nome e categoria, barra di progresso e avviso «VETTA» con il tuo tempo. Ombra del testo opzionale. Il nome viene dalle salite del percorso, come il profilo della salita.
- **Stratega**: scegli le due cifre grandi (distanza, tempo alla prossima vetta, tempo all'arrivo, dislivello, VAM, pendenza, ora d'arrivo, altitudine, distanza alla vetta).
- **Clinometro**: scala in due parti (estremo superiore compresso), pannello riorganizzato in schede, palette Wahoo a 11 fasce, targhetta argentata ALTGRAPH© e lancetta lunga nascosta dietro l'arco interno.
- **Font**: nuovo font per i dati (Saira, Saira Narrow, Oswald, SIL OFL) per i numeri di tutte le viste, indipendente dal font del testo.
- **Mappa**: il percorso e la linea dell'Orizzonte sulla mappa usano ora lo schema di colori scelto.
- **Orizzonte**: distanza di previsione di 500 m e altri miglioramenti nel seguire la strada.

## VERSIONE 3.0.54: SECONDO ARCO DEL CLINOMETRO, ARCHI LATERALI, ZONE E ALONE

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_3054.png" alt="Clinometer with side arcs" width="270" />
</p>

- **Il doppio arco ora è configurabile**: l'arco interno può mostrare pendenza media, velocità, potenza, frequenza cardiaca o cadenza, con due lancette opzionali.
- **Zone**: frequenza cardiaca in 5 zone in base alla tua FC max e potenza in 7 zone in base al tuo FTP, con la zona indicata come "Z3". L'arco della velocità usa i colori di un contagiri (mph con unità imperiali).
- **Archi laterali** per anello aperto, cerchio quasi chiuso e anello bussola: scegli un dato per ogni lato, con scala, colori di zona e puntatore scorrevole propri.
- **Alone**: un morbido bagliore interno del colore di ogni zona in tutti i 15 design, con cursori di intensità e raggio e opzione a colore unico.
- Interruttori per mostrare o nascondere la scala del quadrante principale e quella degli archi secondari. Lancetta bianca con bordo sottile del colore della pendenza, e la cifra grande è centrata sulle sue cifre.
- **Orizzonte (uscita libera)**: i blocchi dello Stratega usano le stesse pendenze del 3D e restano ancorati mentre pedali, il tracciato non resta più su una retta o sulla strada precedente, i nomi delle strade cambiano più in fretta e il clinometro usa la pendenza dell'Orizzonte quando il Karoo indica 0 %.
- Un percorso disattivato non resta più sulla mappa, e lo Stratega usa il carattere scelto in Stile.

## VERSIONE 3.0.53: CLINOMETRO, STRATEGA RINNOVATO E TERRENO DA 5 m PIÙ INTELLIGENTE

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053.png" alt="Stratega altimetrico e Clinometro" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_b.png" alt="Stratega altimetrico con il Clinometro a doppio arco" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_c.png" alt="Stratega altimetrico con il Clinometro a termometro" width="270" />
</p>

### Clinometro (nuovo campo ELITE)

Un quadrante per la pendenza attuale, come il tachimetro di un'auto ma per l'inclinazione. Aggiungi il campo **Clinometro** a un profilo di giro e configuralo in **ELITE > Clinometro**:

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_styles.png" alt="I 15 design del Clinometro" width="640" />
</p>

- **15 design**, ciascuno con la sua miniatura nel selettore: arco, semicerchio, anello aperto, blocchi, arco sottile, senza lancetta, cerchio quasi chiuso, doppio arco (media + attuale), anello bussola, termometro verticale, profilo dal vivo, zone di sforzo, arco con freccia di tendenza, barra orizzontale e livella a bolla.
- **Scala**: completa (-20 % a +20 %), solo salite (0 % a 30 %), mista (-10 % a +25 %) o la tua con Da/A. I colori si distribuiscono in proporzione all'intervallo, con rosso intenso dal 17 % al 25 % e nero oltre.
- **Tacche** ogni 1 %, 5 % e 10 %. I numeri possono essere tutti o solo minimo, 0 e massimo.
- **Tre campi configurabili** sotto: pendenza attuale, media e massima, altitudine, dislivello positivo e negativo, distanza, velocità, velocità media, potenza, battito e cadenza, ciascuno con la sua icona.
- I colori seguono il tuo schema colori, il carattere segue la scheda Stile e il "%" è piccolo e in apice, come nel grafico 3D.
- Design **Zone di sforzo / pendenze max. e min.**: sotto la cifra puoi mostrare la zona di sforzo attuale (nome e intervallo), la pendenza più bassa e più alta del percorso finora, entrambe, o niente.
- Se il Karoo non fornisce la pendenza (ad esempio un simulatore con altitudine fissa), il quadrante usa la pendenza del percorso caricato.

### Stratega altimetrico, rinnovato

- Nuovo layout pulito: distanza residua e tempo alla cima in cifre grandi, più i prossimi blocchi.
- Ora segue il **pannello 2D**: dimensione del blocco, numero di blocchi o la nuova opzione di **distanza totale ("Prossimi X m / km")**. Funziona con percorso, con l'Orizzonte Tattico e in marcia libera.
- **Dove sei**: il tuo blocco ha un bordo bianco sottile e si ombreggia mentre avanzi. Con il segnalino mobile, i blocchi completati si scuriscono e arrivando all'ultimo si carica il gruppo successivo.
- Il **tema del radar** (Oasi, Crogiolo, Foschia, Campo di forza) si applica ai blocchi. Le cifre sono bianche con contorno sottile e ombra, sempre con un decimale e un "%" piccolo e in apice.
- L'avviso di attacco è ora una fascia compatta che non copre più i dati.

### Terreno da 5 m più intelligente con percorso caricato

Dove un pacchetto provinciale da 5 m copre il percorso, il profilo viene affinato con esso, mantenendo l'altitudine del percorso su ponti e gallerie. Nel percorso di prova il dislivello è passato da 802 m a 819 m.

### Orizzonte Tattico

- Nuova opzione **Preferire le strade principali**: a un incrocio l'uscita si sceglie per categoria di strada (principale, secondaria, locale, sentieri).
- La dimensione del sotto-blocco offre ora **Auto** (predefinito) e **20 m**.
- Il segnaposto di incrocio mostra rotatoria (○), incrocio (+) o dubbio (?).

### Altre migliorie

- Etichette di pendenza più grandi nel visore di salita, sfruttando lo spazio tra le vicine.
- Colori del segnalino naturali, e il ciclista del radar prende il colore del segnalino.

## VERSIONE 3.0.50: COLORI DI PENDENZA, IMPOSTAZIONI RAGGRUPPATE E MIGLIORIE DELL'ORIZZONTE (3.0.30 – 3.0.50)

### Schemi di colore della pendenza

Nuovo selettore in **Stile > Stili del profilo e colori > Schema colori pendenza**, con 11 palette. Ogni opzione mostra la sua fascia di colori nel menu a tendina. Si applica al profilo 3D, alla barra del percorso, alla mappa, all'intestazione e al visualizzatore salite. La scala classica di AltGraph resta quella predefinita.

Ogni fascia va da sinistra a destra da una discesa ripida a un muro (oltre il 17 %). I piccoli numeri sopra indicano la pendenza (%) di ogni colore:

| Schema | Colori | Stile |
|---|---|---|
| **AltGraph** (predefinito) | <img src="art/schemes/altgraph.svg?v=2" width="330" alt="AltGraph" /> | La scala classica |
| **Wahoo** | <img src="art/schemes/wahoo.svg?v=2" width="240" alt="Wahoo" /> | Ispirata a Wahoo: grigi, verdi, giallo, arancione e bordeaux |
| **Viridis** | <img src="art/schemes/viridis.svg?v=2" width="270" alt="Viridis" /> | Adatta ai daltonici |
| **Magma** | <img src="art/schemes/magma.svg?v=2" width="270" alt="Magma" /> | Stile lava |
| **Turbo** | <img src="art/schemes/turbo.svg?v=2" width="270" alt="Turbo" /> | Arcobaleno vivace |
| **Cividis** | <img src="art/schemes/cividis.svg?v=2" width="270" alt="Cividis" /> | Adatta ai daltonici |
| **Alpenglow** | <img src="art/schemes/alpenglow.svg?v=2" width="270" alt="Alpenglow" /> | Tramonto alpino |
| **Oceano e fuoco** | <img src="art/schemes/ocean-fire.svg?v=2" width="270" alt="Oceano e fuoco" /> | Discese fredde, salite calde |
| **Terreno** | <img src="art/schemes/terrain.svg?v=2" width="270" alt="Terreno" /> | Aspetto da mappa fisica |
| **Neon** | <img src="art/schemes/neon.svg?v=2" width="270" alt="Neon" /> | Stile ciclocomputer moderno |
| **Ambra monocromatica** | <img src="art/schemes/amber.svg?v=2" width="270" alt="Ambra monocromatica" /> | Sobria ed elegante |

### Impostazioni più chiare

* Ogni scheda (Stile, 3D, 2D, VAM, Pro ed Elite) è organizzata in **gruppi comprimibili**: schede colorate con icona, riepilogo delle opzioni e freccia. Disponibile in sei lingue.
* Lo sfondo bianco dei grafici si trova ora in *Stili del profilo e colori*.

### Intestazione 3D e dati Karoo

* Otto dati Karoo in più per l'intestazione 3D: dislivello, pendenza, potenza normalizzata, altitudine, velocità, distanza, W/kg e potenza media. Senza percorso sono disponibili anche potenza, frequenza cardiaca e cadenza. Senza dato compare «--».
* Corretto: la velocità media rimaneva a 0. Ora usa una media propria in movimento quando Karoo non la fornisce.
* Opzione per arrotondare le pendenze del grafico 3D a numeri interi (disattivata di default, un decimale).
* Intestazione: l'unità non si sovrappone più al titolo, separatori sottili tra le colonne, niente etichette di distanza negative, numeri grandi senza sovrapposizioni con i caratteri XL/XXL e nuova dimensione XXL.

### Grafici

* Asse verticale automatico con preimpostazioni, margine inferiore del 5 %, animazione più rapida e selettore dell'esagerazione verticale (da x5 a x40).
* Linee di separazione dei blocchi opzionali, opzione per nascondere le linee di quota (il testo resta), profilo 2D piatto opzionale e pulsanti di zoom configurabili per grafico.
* Visualizzatore salite: le etichette di distanza dell'asse X non si sovrappongono più e il tratteggio del muro di rapporto è più pulito.
* Profilo TV 2D: i testi si adattano allo spazio senza uscire né sovrapporsi, scompare il titolo «Elenco salite» e i nomi delle vette vengono posizionati quando c'è spazio.

### Orizzonte tattico (senza percorso)

* Correzioni: dopo inversioni a 180° sulla stessa strada, rotatorie trattate come a senso unico, strada prevista troncata nei segmenti molto corti (lo 0 % davanti sui rettilinei) e vista bloccata a 500 m.
* La distanza predittiva è separata dallo zoom, con opzione per allinearlo al radar. È la vista predefinita e un tocco sul grafico passa a distanze più brevi e poi ricomincia. Opzioni da 1 a 10 km, più 15 e 20 km.
* Avvisi senza percorso, pulsanti di spostamento, baliza al 20 %, nome della via di riserva e linea prevista sulla mappa con tutta la distanza predittiva.
* Al termine di un percorso caricato, o uscendone con una deviazione, la vista torna all'Orizzonte tattico finché non lo riprendi.

### Percorsi

* **Percorso percorso in senso inverso** (opzione di Karoo): distanze, dislivello e salite vengono ora azzerati correttamente.
* Distanza dell'uscita presa da Karoo e avanzamento azzerato nei percorsi circolari.
* Niente scorrimento continuo con la baliza fissa e migliore riconoscimento delle uscite dalle rotatorie e della continuazione sulla strada principale.

### Terreno a 5 m

<p align="center">
 <img src="art/terrain_5m_vs_30m.png?v=1" alt="La stessa strada di 3 km campionata su una griglia da 30 m e da 5 m" width="900" />
</p>

**La stessa strada con due risoluzioni di griglia.** Una sezione di 3 km del modello MDT05: la griglia da 30 m (la risoluzione abituale predefinita) trasforma la strada in grandi gradini e smussa le piccole salite e discese, mentre quella da 5 m segue il terreno reale. Nel dettaglio di 600 m la griglia da 30 m si discosta fino a 1,7 m dal terreno a 5 m e, in media su tutta la sezione, di 0,4 m (la griglia da 5 m è il riferimento: si misura il dettaglio perso a 30 m, non la precisione assoluta). La griglia da 30 m della figura è calcolata dagli stessi dati MDT05: cambia solo la risoluzione.

* L'indice delle province è incluso e visibile offline; ora comprende anche Granada, Guadalajara, Huelva e Huesca.

---

## VERSIONE 3.0.29: ORIZZONTE TATTICO, MAPPA SENZA PERCORSO E TERRENO A 5 m IN TUTTA LA SPAGNA

* **Intestazione 3D senza percorso**: ora puoi scegliere velocità attuale e velocità media, oltre a dislivello, distanza, altitudine e pendenze. Le opzioni sono in **PRO > Intestazione 3D senza percorso**.
* **Road Horizon migliorato**: riconoscimento più affidabile della strada sotto il ciclista in incroci, strade collegate e zone con pochi dati, con mantenimento della strada attuale e migliore recupero fuori mappa.
* **Linea prevista sulla mappa**: senza percorso caricato mostra la strada prevista colorata per pendenza. Si può attivare o disattivare e usare con sfumatura morbida da **PRO**.
* **Percorsi caricati**: continuano a funzionare come navigazione, con tracciato, salite e sovrapposizione sulla mappa.
* **Terreno a 5 m**: disponibile per 22 province: A Coruña, Albacete, Alicante, Almería, Asturie, Badajoz, Barcellona, Biscaglia, Burgos, Cantabria, Castellón, Ceuta, Ciudad Real, Cuenca, Cáceres, Cadice, Cordova, Madrid, Murcia, Valencia, Álava e Ávila.

---

## VERSIONE 3.0.27: ORIZZONTE TATTICO (ROAD HORIZON) E TERRENO A 5 m PER LA SPAGNA
Le ultime versioni aggiungono la previsione della strada davanti a te quando non c'è un percorso caricato, un terreno più preciso e gli strumenti per gestirlo.

### Orizzonte tattico (Road Horizon): previsione senza percorso

* Mostra il profilo altimetrico della strada che hai davanti quando non c'è un percorso caricato, nella vista 3D e nel radar altimetrico. Segue la strada su cui ti trovi usando le mappe offline del Karoo e un modello del terreno, e disegna i chilometri successivi con i consueti colori di pendenza.
* Usa gli stessi modi di baliza dei percorsi: baliza fissa al 20 % della finestra (20 % dietro di te, 80 % davanti) oppure baliza mobile con salti di pagina. La griglia dei blocchi resta ancorata alla strada, quindi percentuali e colori non cambiano mentre avanzi.
* Incroci: quando la strada davanti non è chiara, il profilo continua a disegnarsi. Scegli la regola da seguire: sinistra, dritto, destra; la via con lo stesso nome; oppure la svolta minore. Un « ? » opzionale indica dove inizia l'ipotesi, e se esci dal percorso, il calcolo si rifa da solo.
* Riconosce la strada su cui ti trovi dalla tua traiettoria recente, in qualunque verso sia disegnata nei dati della mappa, e preferisce la più vicina. Preferenza opzionale per le piste ciclabili. Ponti e gallerie sono disegnati piatti e le rotatorie prendono l'uscita che prosegue nella tua direzione.
* Messaggi chiari invece di un profilo piatto ingannevole: nessuna mappa offline, nessuna strada rilevata o nessun dato del terreno.
* Calibra le quote con il barometro, mostra un livello di «affidabilità del terreno» e può imparare piccole correzioni dalle tue uscite.
* Opzioni nella **scheda PRO** (riquadro Orizzonte tattico): zoom dell'orizzonte (a passi di 500 m fino a 30 km), dimensione dei sotto-blocchi (50, 100, 250 o 500 m), levigatura del terreno, direzione da fermo, dove mostrarlo (radar, 3D o entrambi), avviso di salita ripida, pendenza massima e un pulsante di ripristino. Ogni opzione ha una breve descrizione e rispetta le unità metriche o imperiali.
* Si applica solo alle uscite libere: con un percorso caricato, tutto funziona come prima.

### Terreno a 5 m per provincia (Spagna)

* Terreno opzionale con risoluzione di 5 m, ricavato dal **MDT05** dell'Instituto Geográfico Nacional (CNIG), che si installa provincia per provincia dalla scheda PRO. Il selettore compare quando la mappa della Spagna (`spain.map`) è nelle mappe offline del Karoo.
* Disponibili ora: Alicante, Almería, Murcia e Valencia. Si aggiungono altre province a poco a poco. Puoi eliminare una provincia in qualsiasi momento per liberare spazio, e dove non ne è installata nessuna si usa il terreno a 30 m.
* In prove su circa 58 km di uscite registrate intorno ad Alicante, l'errore tipico del dislivello previsto nei 500 m successivi è sceso da circa 2,3 m a meno di 1 m. I risultati possono variare in altre zone.
* Dati del terreno: Obra derivada de MDT05 CC-BY 4.0 scne.es (Instituto Geográfico Nacional).

### Gestione del terreno

* Il terreno a 30 m si scarica via Wi-Fi (e, se lo consenti, con dati mobili) per la zona intorno a te, con un raggio da 10 a 210 km. Il pulsante «Scarica il terreno ora» diventa verde quando c'è tutto.
* Elimina il terreno scaricato con un solo pulsante, oppure lascia che AltGraph elimini quello che non usi più dopo 30, 60, 90 o 180 giorni.
* Il terreno è salvato nella cartella propria di AltGraph, quindi non richiede alcun permesso di archiviazione.

### Zoom e comandi

* Ingrandisci e riduci sono disponibili come azioni extra del Karoo, per i telecomandi che possono attivarle (il Karoo riserva i propri pulsanti al cambio di pagina).
* Il radar altimetrico segue sempre lo zoom della mappa, e il 3D Globale può seguire facoltativamente lo zoom del radar.
* Zoom in base alla velocità, opzionale per i percorsi caricati: da 250 m a bassa velocità fino a 5 km ad alta velocità.

### Prova con un'uscita registrata

* Un pulsante della scheda PRO riproduce un file GPX e indica quanta parte della strada e delle quote previste coincide con l'uscita reale.

---

## VERSIONE 3.0: EVOLUZIONE

La versione 3.0 rende AltGraph più facile da configurare, più chiaro al sole e più utile in strada.

* **Modelli di impostazioni** (scheda Stile): Montagna, Pianura e gravel, Gara e Pulito applicano in un colpo solo un insieme di opzioni visive. Il modello scelto resta segnato finché non modifichi nulla. Non toccano mai FTP, peso, licenza, avvisi vocali né la trasmissione. Include «Ripristina impostazioni visive».
* **Sfondo bianco e stile Poster**: grafici con sfondo bianco e uno stile Poster (corpo nero, linee di blocco dorate, barra di scala laterale); pulsanti di zoom e testi del visualizzatore di salite adattati alla modalità chiara.
* **Scala verticale adattata al tratto visibile** (opzionale): il profilo si adatta alle quote visibili (mediana su 3 punti, margine in alto, regola del livello del mare, isteresi) e mostra l'esagerazione verticale (es. `14x`).
* **Filtro dei punti di interesse**: un interruttore principale apre l'elenco dei tipi Hammerhead (punto di ristoro, bancomat, bar, caffetteria, punto panoramico, acqua, cantina…). Si filtra per il tipo reale del punto, non per il nome.
* **Prossimo rifornimento** (opzionale): distanza dal prossimo punto acqua, ristoro, cibo, caffetteria, negozio, distributore o bar del percorso.
* **Ora di arrivo stimata e ritmo di dislivello** (opzionali): arrivo calcolato con la tua velocità media in movimento e dislivello all'ora.
* **Visualizzatore di salite**: voto di difficoltà opzionale (simile all'indice Fiets) e riepilogo vocale in vetta con il tuo tempo, la pendenza media e la VAM.
* **Radar altimetrico**: rispetta gli angoli arrotondati del Karoo, la fascia a sinistra è riempita con il percorso già fatto, il tratto percorso è ombreggiato insieme alle sue percentuali, il % resta visibile anche se un tratto è più lungo dello schermo e la pendenza massima è posta dove si verifica.
* **Intestazione 3D più flessibile**: il nome del percorso e le pendenze (attuale, media e massima) sono interruttori separati; barra di scala opzionale, testo di pendenza nero su giallo e arancione (opzionale) e linee dei tornanti leggibili su sfondo bianco.
* **Dettagli**: pulsanti di zoom e di cambio pagina più piccoli, arrotondati e allineati; niente cartellini «OASIS»; separazione dei blocchi continua.
* **Dislivello accumulato più affidabile**: il dislivello usato da traguardi e riepilogo vocale filtra il rumore e la lenta deriva del barometro (una salita conta solo oltre 2 m).
* **Unità metriche o imperiali** (scheda Stile): i testi dei grafici, del radar, del visualizzatore di salite, del profilo TV 2D e del pannello passano a piedi e miglia. Anche gli avvisi vocali seguono le unità scelte.
* **Legenda della scala dei blocchi opzionale**: il testo «Ogni blocco = X / Ogni sotto-blocco = Y» sotto il grafico 3D può essere nascosto e il profilo guadagna quello spazio (il modello Pulito lo nasconde).

---

## VERSIONE 2.8: BALISE PERSONALIZZABILE, TRASMISSIONE E RAPPORTO CONSIGLIATO

* **Baliza del ciclista nel 3D globale**: posizionamento esatto per distanza (senza sfasamento) e opzioni di dimensione, forma (cerchio, rombo, freccia) e colore nel pannello.
* **Rapporto consigliato**: calcolato in base alla pendenza nella tua posizione esatta e alla tua **trasmissione** (corone e pignoni configurabili nella scheda 3D). Il visualizzatore dei passi mostra «Rec. ⚙ XxY» in base alla pendenza media.
* **Nuova icona ciclista KGhost**: bianca con bordo nero interno per il rivale virtuale, riempimento rosso con bordo rosso intenso per il ciclista; freccia più sottile e corta.
* **Nuovi valori predefiniti**: rotazione TV 2D ed evidenziazione delle salite attive; barra potenza, barra in prospettiva isometrica, barra energia e segmenti Strava disattivati.
* Etichetta «Barra zona di allenamento» tradotta in tutte e 6 le lingue.
* **Comportamento del segnalino in 3D**: scegli tra segnalino fisso (al 20%, il grafico scorre; predefinito) o segnalino mobile con salto di pagina. I blocchi sono ancorati al percorso, quindi percentuali e colori non cambiano più durante l'avanzamento.
* **Distanza del percorso**: totale e rimanente nel grafico 3D. Se nascondi il rapporto consigliato, il profilo scende e diventa più alto.
* **Profilo più pulito (opzionale)**: unisce i blocchi vicini dello stesso colore (No / Auto in base allo zoom / Sempre) e nasconde le percentuali in un intervallo (es. da -2 a 2).
* **Etichetta di pendenza «Pulita» (opzionale)**: numero bianco alto senza riquadro, con un sottile contorno esterno e ombra, e un piccolo % come simbolo dei gradi. Usa il tuo carattere e vale per il 3D globale e il visualizzatore dei passi.
* **Miglioramenti 3D**: le etichette di pendenza restano sopra l'ombreggiatura del tratto percorso, l'etichetta cresce con lo zoom, il righello mostra le distanze dei sotto-blocchi con zoom alto e i tornanti hanno una piccola linea verticale sul grafico.
* **Mappa**: la sovrapposizione della pendenza e la sua sfumatura vengono ridisegnate quando cambi l'impostazione.
* **Versione 2.9.2**: il rapporto consigliato usa la pendenza reale subito davanti al ciclista (senza sfasamento con i blocchi); senza intestazione, l'indicatore del rapporto passa sotto lo zoom e il grafico scende e cresce; «Percorso/Mancano» è più grande, sotto la linea di altitudine e con il tuo carattere; le percentuali dei blocchi già percorsi sono attenuate; nuova opzione per unire i blocchi vicini entro un margine di pendenza (0 = disattivato, il blocco usa la media e il suo colore).
* **Versione 2.9.3**: rapporto consigliato in base allo sforzo (cadenza obiettivo: salite 70-85, pianura 85-95, discese 90-100 rpm; velocità stimata con FTP, peso e FC); dislivello totale e rimanente accanto a «Percorso/Mancano», con opzione sinistra o destra; la percentuale di ogni blocco sta sempre dentro il profilo; indicatore del rapporto sotto lo zoom anche in orizzontale, con il grafico più in basso.
* **Versione 2.9.4**: corretti i pulsanti di zoom e di scorrimento pagina nel grafico globale 3D (quelli di scorrimento coprivano lo zoom); pulsanti di scorrimento più piccoli e della stessa dimensione del cerchio visibile; ridisegno immediato a ogni pressione.
* **Versione 2.9.5**: il dislivello accanto a «Percorso/Mancano» diventa opzionale (disattivato di default) e i dati salgono sulla riga dei pulsanti di zoom; il righello mostra più decimali (9,95 km); le strade percorse due volte vengono sdoppiate sulla mappa (andata e ritorno, una per lato).
* **Versione 2.9.6**: i pulsanti di zoom salgono in alto ogni volta che «Mostra dati nell'intestazione» è disattivato, anche se «Mostra pendenza massima» resta attiva.
* **Versione 2.9.7**: avviso di salita (un banner durante il percorso 400 m prima di ogni salita con nome, lunghezza, pendenza e categoria), pannello in modalità scura e chiara con interruttore sole/luna, un unico FTP condiviso da tutta l'app e impostazioni meglio organizzate. L'opzione incompiuta del virtual pacer è stata rimossa.
* **Versioni 2.9.8–2.9.10**: migliore leggibilità al sole nel **Profilo TV 2D**: linea rimanente in bianco ad alto contrasto, linea verticale del ciclista limitata all'altezza del profilo, dislivello percorso e rimanente, posizionamento intelligente delle etichette di km/dislivello rimanenti ed elenco delle salite con segno ✓.
* **Versione 2.9.11**: l'elenco delle salite scende in modalità verticale per non restare attaccato al titolo.
* **Versioni 2.9.13–2.9.16** (correzioni): nei percorsi di andata e ritorno sulla stessa strada viene scelto il tratto che corrisponde al senso di marcia (non salta più al tratto di ritorno mentre stai ancora salendo e il profilo non va più al contrario); caricando un altro percorso non restano più salite né linee della mappa del percorso precedente; nel Profilo TV 2D verticale le etichette orizzontali di km e dislivello sono limitate ai due estremi e la minimappa usa tutta la larghezza quando non ci sono salite.
* **Versione 2.9.17**: nuova opzione di **sfondo bianco** nei grafici; etichette orizzontali di km e dislivello nel Profilo TV 2D verticale; correzioni di layout del pannello in tutte le lingue; il carattere e la dimensione scelti si applicano a tutto il profilo 3D; ombreggiatura direzionale del rilievo.
* **Versione 2.9.18**: nuova opzione di **scala verticale adattata al tratto visibile** (profilo 3D, disattivata di default): la forma del terreno resta visibile con zoom brevi. È opzionale perché, ad alcuni zoom, una pendenza dell'1,5 % può sembrare un passo di montagna.
* **Versione 2.9.19**: nuovo stile **Poster** per lo sfondo bianco (corpo nero, linee di blocco dorate e numeri di pendenza bianchi); pulsanti di zoom e testi del visualizzatore di salite adattati alla modalità chiara; il tratto già percorso si scurisce nello stile Classico e si schiarisce nel Poster; nell'intestazione 3D il nome del percorso e le pendenze (attuale, media e massima) sono interruttori separati; nel profilo 2D i valori rimanenti non hanno più il segno meno.
* **Versione 2.9.20**: rifiniture dello stile Poster: linee di separazione dei blocchi continue in tutte le modalità; pulsanti di zoom più piccoli, arrotondati e traslucidi con i simboli centrati; pulsanti di cambio pagina all'altezza dello zoom; il nome del percorso regola la posizione di zoom, ingranaggio e pulsanti di pagina.
* **Versione 2.9.21**: barra di scala laterale nello stile Poster; frecce del vento più distanti dal nastro; la quota della vetta sostituisce quella del blocco quando coincidono; etichette di pendenza dello sfondo bianco classico con riempimento bianco, bordo nero e ombra scura.
* **Versione 2.9.22**: rifiniture dell'asse adattato: la vetta resta sempre dentro il grafico, regola del livello del mare, isteresi del 20 %, costanti regolabili ed etichetta di **esagerazione verticale** (es. `14x`); riempimento piatto dei blocchi (senza velo) sullo sfondo bianco classico; niente cartellini «OASIS» nel profilo delle salite.
* **Versione 2.9.23**: l'asse adattato usa un filtro mediano e lascia aria in alto (i dati occupano il 70 % dell'altezza, fattore verticale 15, minimo 30 m); **testo di pendenza nero su giallo e arancione** (opzionale); **barra di scala laterale** opzionale per il grafico del percorso 3D e il profilo delle salite (attiva di default); le linee dei tornanti sono nere con bordo bianco su sfondo bianco; **filtro dei punti di interesse** con un interruttore principale che apre l'elenco dei tipi Hammerhead (punto di ristoro, bancomat, bar, caffetteria, punto panoramico, acqua, cantina…).

---

## VERSIONE 2.3: AVVISI VOCALI TIPO DI SUPERFICIE (STERRATO / TRAIL / ASFALTO) & SELETTORE VOCE

Nella versione 2.3, AltGraph amplia le funzionalità del **Voice Copilot** con il rilevamento del tipo di superficie e la personalizzazione acustica:

* **Avvisi per Settori di Superficie (Sterrato / Sentiero / Asfalto)**:
  * Rilevamento automatico del fondo stradale tramite POI/waypoint nel percorso (`gravel`, `grava`, `ripio`, `sterrato`, `kies`, `trail`, `sendero`, `mtb`, `singletrack`, `asfalto`, `asphalt`, `road`, `paved`).
  * Avviso vocale anticipato all'ingresso del settore con tipo di superficie e lunghezza esatta fino alla variazione successiva. Esempio: *"Ingresso nel settore sterrato, per 2,4 chilometri"* o *"Ingresso nel settore sentiero, per 800 metri"*.
  * Interruttore dedicato nelle impostazioni **ELITE > Copilota Vocale**.
* **Selettore Voce Femminile / Maschile**:
  * Consente di scegliere nelle impostazioni tra timbro vocale femminile o maschile.
* **Precisione & Sincronizzazione Ottimizzate**:
  * Avvisi per la cima (500m e 100m) perfettamente calibrati in tempo reale senza ritardi.
  * Correzione degli annunci di posizione rispetto al rivale virtuale (Ghost) nei cambi al comando.
  * Localizzazione completa in tutte le 6 lingue (Italiano, Spagnolo, Inglese, Tedesco, Francese, Portoghese).

---

## VERSIONE 2.2: COPILOTA VOCALE ALTIMETRICO PROFESSIONALE (AUDIO BLUETOOTH)

> [!NOTE]
> **Requisito audio su Karoo 2 e Karoo 3**: L'altoparlante/cicalino interno integrato nei dispositivi Hammerhead Karoo è progettato a livello hardware esclusivamente per i bip di sistema a volume fisso (radar e svolte di navigazione). Per ascoltare la voce umana sintetizzata (Text-to-Speech) del Copilota, è **indispensabile collegare un dispositivo audio Bluetooth** (auricolari, cuffie a conduzione ossea tipo Shokz o un mini altoparlante Bluetooth sul manubrio). Una volta connesso il dispositivo Bluetooth, il sistema Karoo abiliterà automaticamente il cursore del volume multimediale.

Nella versione 2.2, AltGraph introduce un sistema completo di **avvisi vocali audibili (Voice Copilot)** in background tramite Bluetooth e configurabile nella sezione **ELITE**:

* **Annunci di Salite e Cime**:
  * Annuncio vocale in avvicinamento all'inizio della salita con nome, chilometri di ascesa, pendenza media e categoria ufficiale.
  * Progressione della salita: annuncio vocale a ogni chilometro superato con indicazione della pendenza istantanea.
  * Doppio avviso per la vetta: avvertimento a 500 metri e promemoria finale a 100 metri dallo scollinamento.
* **Avviso di Aumento di Pendenza (Slope Ahead)**:
  * Analizza il percorso e avverte in anticipo quando i metri successivi superano la soglia di pendenza media impostata dal ciclista (regolabile a 6%, 7%, 8%, 9%, 10% o 12%). Esempio: *"La salita si indurisce: prossimi 500 metri al 10.4 per cento di media."*
* **Rilevamento Falsipiani e Tratti di Recupero**:
  * Segnala quando un tratto ripido spiana, consentendo di rifiatare e rilanciare l'andatura.
* **Muri e Rampe Estreme**:
  * Avviso preventivo per rampe del 15% o superiori per impostare in anticipo il rapporto ideale.
* **Tornanti (Apex Cues)**:
  * Annunci vocali prima di tornanti stretti con marcata variazione di dislivello.
* **Traguardi di Dislivello Accumulato**:
  * Annuncio vocale al raggiungimento di traguardi di dislivello positivo (ogni 250m o 500m) con lettura dell'altitudine corrente.
* **Riepilogo Periodico della Corsa**:
  * Annuncio periodico configurabile (ogni 3, 5, 10, 15 o 20 km) con distanza percorsa, velocità media e dislivello accumulato.
* **Avviso di Cadenza Bassa in Salita**:
  * Segnale preventivo se la cadenza scende sotto le 60 pedalate al minuto su pendenze superiori all'8%.
* **Allerta Batteria Anaerobica W'bal**:
  * Avviso urgente quando la riserva anaerobica scende sotto il 20% per gestire le energie.
* **Radio-Corsa KGhost (Distacco e Sorpasso)**:
  * Lettura periodica di distacco metrico e cronometrico rispetto al ciclista virtuale (Ghost), personalizzabile ogni 500m, 1 km, 2 km o 5 km.
  * Avvisi istantanei di cambio comando quando superi il Ghost o vieni superato.
* **Punti d'Acqua (POI)**:
  * Notifica vocale a meno di 150 metri da fontane o rifornimenti d'acqua sul tracciato.
* **Fedeltà Acustica e Gestione Audio Intelligente**:
  * Tono preliminare di attenzione (Pre-Chime): emette un segnale acustico prima del parlato per riattivare le cuffie Bluetooth ed evitare frasi mozzate.
  * Cadenza vocale bilanciata (0.95x) per una chiarezza impeccabile controvento.
  * Motore TextToSpeech nativo con attenuazione musicale (audio ducking) e coda anti-sovrapposizione a priorità dinamica.

---

## VERSIONE 1.1.0 ELITE: PASSI DI MONTAGNA DEFINITI DALL'UTENTE (POI)

La novità più attesa per il cicloturismo e le granfondo: **definire con precisione millimetrica le vere salite di montagna ed evitare che gli algoritmi automatici spezzino in due un colle a causa di tratti pianeggianti o falsipiani intermedi**.

### Come funziona?
1. **Rilevamento tramite POI nel percorso (Komoot, Strava, RideWithGPS o Karoo Dashboard)**:
 - Punto iniziale: `INIZIO: NomeSalita` o `INICIO: NomeSalita` (es: `INIZIO: Passo dello Stelvio`).
 - Cima del passo: `CIMA: NomeSalita` o `PASSO: NomeSalita` (es: `CIMA: Passo dello Stelvio`).
 - *Oppure solo Cima*: Indicando solo `CIMA: Mortirolo`, AltGraph risale a ritroso lungo il rilievo fino a localizzare il fondovalle naturale.
2. **Categorizzazione Ufficiale e Forzata**:
 - **Automatica secondo Vuelta a España / APM**: AltGraph calcola distanza, dislivello accumulato, pendenza media e assegna la categoria ufficiale (4ª, 3ª, 2ª, 1ª o Fuori Categoria / HC).
 - **Categoria Forzata Manuale**: Aggiungendo la categoria tra parentesi quadre (es: `CIMA: Stelvio [HC]`, `[1C]`, o `[2C]`), il sistema la rispetta all'istante.
3. **Prevalenza Assoluta**:
 - Le salite personalizzate **sostituiscono e annullano le salite automatiche**, unendo i falsipiani e mostrando il nome reale nel **Visualizzatore Salite**, nel **Profilo TV 2D** e nella **Barra Percorso**.
4. **Persistenza per Percorso e Catalogo Globale GPS (Stile Dashboard)**:
 - **A livello di Percorso**: La salita resta memorizzata per l'itinerario attivo e viene ricaricata istantaneamente nelle uscite successive anche senza POI originari.
 - **A livello Globale GPS**: Salvata con coordinate GPS di inizio e cima esatte; qualunque altro percorso che transiti per gli stessi punti riconosce e attiva automaticamente la salita!
5. **Icone Ciclisti Ridisegnate**:
 - Nuove icone vettoriali aerodinamiche da cronometro / triathlon, ingrandite per una leggibilità perfetta nella barra degli avvisi.

## NUOVA INTEGRAZIONE: WIDGET KGHOST NEL RADAR ALTIMETRICO (v1.0.85 ELITE)

Nelle Funzioni Radar Elite è ora possibile attivare il **Gap [KGhost](https://github.com/lockevod/KGhost)**, visualizzando in tempo reale sulla barra degli avvisi del Radar Altimetrico la sfida contro il ciclista virtuale (Ghost):
- **Visualizzazione Doppia Professionale**: Ciclista reale in rosso bordeaux e ciclista Ghost in grigio chiaro metallizzato con sfumatura sottile, collegati da una freccia dinamica che punta verso il leader.
- **Posizionamento Tattico in Tempo Reale**: Se sei in vantaggio, il tuo ciclista compare in testa (a destra in orizzontale, in alto in verticale). Se il Ghost è avanti, prende la testa visiva.
- **Metriche Live**: Distacco preciso in tempo e distanza in tempo reale (es. `+4:46 / +3.7 km`).
- **Alternanza Intelligente**: Ciclo fluido di 4 secondi tra il widget del Ghost e gli avvisi di salite/muri.
- **Ringraziamenti e Collaborazione Speciale**: Questa funzionalità nasce dalla stretta collaborazione tra **AltGraph** e l'applicazione [**KGhost**](https://github.com/lockevod/KGhost) creata per Hammerhead Karoo. È necessario avere installata l'app [**KGhost**](https://github.com/lockevod/KGhost), e ringraziamo di cuore i suoi sviluppatori per la disponibilità e la cooperazione.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_kghost_settings.png" width="230" alt="Impostazione Gap KGhost in Radar Elite" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_kghost_radar.png" width="230" alt="Widget KGhost su Radar Altimetrico" />
</p>

## VERSIONE 1.0.78: PROFILO TV 2D (ELITE)

- **Profilo TV 2D (Novità ELITE)**: Nuovo campo dati visivo che replica i profili altimetrici delle trasmissioni televisive dei Grandi Giri (Giro d'Italia, Tour de France, La Vuelta). Disegna la sagoma dell'intera tappa e colora dinamicamente in tempo reale l'area percorsa con la tonalità neon preferita (**Rosa Giro d'Italia**, **Giallo Tour de France**, **Rosso La Vuelta**, Verde Classiche, Ciano o Bianco Puro).
- **Rilevamento Salite e Elenco Centrato**: Evidenziazione dei colli in grigio chiaro ad alto contrasto sul profilo e sulla minimappa del percorso, con intestazione centrata e dettagli completi (categorie, distanze e pendenze medie).
- **Rotazione Orizzontale a 90°**: Impostazione esclusiva nel menu Elite per ruotare il grafico di 90° e sfruttare la massima larghezza visiva sul Karoo.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/rutapuritoTV.png" width="500" alt="Profilo TV Bianco" />
</p>
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv.png" width="250" alt="Profilo TV Giallo" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv1.png" width="250" alt="Profilo TV Rosa" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltvve.png" width="250" alt="Profilo TV Rosso" />
</p>

## VERSIONE 1.0.44: PACING DINAMICO E SFUMATURE FLUIDE

- **Power Guide / Pacing (Novità ELITE)**: Sistema intelligente di gestione del ritmo integrato nel Radar Altimetrico. In base alla tua FTP, Altgraph calcola in tempo reale i watt ideali per ogni tratto della salita e mostra avvisi strategici sullo schermo (` OBIETTIVO: 240W` o ` SPINGI: 300W`). Il tuo direttore sportivo personale sul manubrio!
- **Sfumature Fluide (Novità ELITE)**: Opzione per ammorbidire le transizioni visive tra blocchi di pendenza differente nel Radar Altimetrico.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_smooth_gradients_v2.png" width="400" alt="Sfumature Fluide" /></p>

## VERSIONE 1.0.43: TEXTURE DEL TERRENO (GRAVEL/MTB)

- **Texture di Superficie (Novità ELITE)**: Attiva texture dinamiche del terreno sul nastro 3D (pattern per ghiaia e sterrato sovrapposti al dislivello).

## STABILITÀ, RISOLUZIONE E MOTORE DI TRACCIAMENTO (v1.0.10 - v1.0.40)

- **Risoluzione Radar Personalizzabile**: Imposta la risoluzione su **20m, 50m, 100m, 150m, 300m, 500m o 1km**.
- **Motore di Tracciamento GPS Blindato**: Algoritmo riscritto per eliminare salti al km 0 durante i ricalcoli del percorso.
- **Traduzioni Native**: Completamente tradotto in italiano, inglese, spagnolo, francese, tedesco e portoghese.

## VERSIONE 1.0.9: ISTOGRAMMA DELLE ZONE DI PENDENZA ELITE

- **Zone di Pendenza (Istogramma %)**: Visualizza il tempo e la percentuale di distanza trascorsa in ciascuna delle 8 fasce di pendenza (dalla discesa alle pendenze estreme >17%).

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_gradient_zones.png" width="300" alt="Zone di Pendenza" /></p>

## VERSIONE 1.0.5: SCALA DINAMICA E TRACCIATO A COLORI

| Percorso a Colori | Dettaglio Tratti Duri | Vista Singola Salita |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors.png" width="220" alt="Percorso 1" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_2.png" width="220" alt="Percorso 2" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_3.png" width="220" alt="Salita" /> |

## VERSIONE 1.0.0: RADAR ALTIMETRICO ED ESPERIENZA PRO

### Radar Altimetrico (Sovrapposizione Mappa 3D)
Sovrappone l'altimetria prospettica direttamente sulla mappa di navigazione del Karoo.
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_radar_altimetrico.png" width="400" alt="Radar Altimetrico" />
</p>

## Schermate Reali su Karoo 3

| Pannello Stile | Menu Selezione | Dashboard Completa |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_settings_estilo.png" width="220" alt="Stile" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_data_selection.png" width="220" alt="Selezione" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_dashboard_completo.png" width="220" alt="Dashboard" /> |

| Altimetria 3D (200m) | Altimetria 3D (1km) | Altimetria 3D (10km) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile.png" width="220" alt="3D 200m" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_1km.png" width="220" alt="3D 1km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_10km.png" width="220" alt="3D 10km" /> |

| Altimetria 3D (20km) | Altimetria 3D (200km) | Visore Salite (3ª Cat) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_20km.png" width="220" alt="3D 20km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_200km.png" width="220" alt="3D 200km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer.png" width="220" alt="Visore Salite 3ª Cat" /> |

| Visore Salite (HC) | Visore Salite (Isometrico) | GPS Isometrico (Globale) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_especial.png" width="220" alt="Visore HC" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_iso.png" width="220" alt="Visore Iso" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_gps.png" width="220" alt="GPS Iso" /> |

---

## Suite di 6 Modelli di Altimetria Rivoluzionari
1. ** Classica 3D**: Profilo con bisello 3D elegante, sfumatura continua 0–15% ed etichette nitide.
2. ** Orizzonte Isometrico**: Prospettiva cockpit 3D con fascio di luce dinamico inclinato alla pendenza.
3. ** Oasi e Crogioli Tattici**: Evidenziazione di tratti di recupero (` OASIS`) e allarmi per rampe ripide (` MURO`).
4. ** Campo di Forza e Fatica**: Linee di tensione gravitazionale e guida di ritmo VAM.
5. ** Monolito di Ossidiana**: Cristallo di ossidiana sfaccettato scuro con nucleo di plasma radiante.
6. ** Mappa Isometrica Globale**: Ricostruzione isometrica reale della strada dai dati GPS.

### Scala delle Pendenze ad Alta Visibilità

| Pendenza | Colore | Tonalità | Sensazione / Terreno |
| :--- | :---: | :--- | :--- |
| **≤ -10.0%** | | Blu navy scuro | Discesa molto ripida |
| **-10.0% a -5.0%** | | Blu scuro | Discesa sostenuta |
| **-5.0% a -2.0%** | | Blu medio | Discesa lieve |
| **-2.0% a < 0.0%** | | Celeste chiaro | Falsopiano in discesa |
| **0.0% a 3.0%** | | Verde foresta intenso | Pianura / Falsopiano in salita |
| **3.0% a 5.0%** | | Giallo intenso | Salita moderata |
| **5.0% a 8.0%** | | Arancione intenso | Salita impegnativa |
| **8.0% a 10.0%** | | Arancione mattone | Rampa dura |
| **10.0% a 13.0%** | | Rosso intenso | Muro duro |
| **13.0% a 17.0%** | | Granata scuro | Muro estremo |
| **> 17.0%** | | Nero pece | Pendenza estrema (>17%) |

### Architettura Zero-Allocation per Karoo 3
* Motore di rendering privo di allocazione di memoria: zero pause del Garbage Collector (GC).
* Riutilizzo in tempo reale dei buffer Bitmap e Canvas.

---

## ALTGRAPH vs Climber Nativo di Karoo
ALTGRAPH non sostituisce il Climber nativo, ma lo completa offrendo una **prospettiva grafica totale**:
- **Avanzamento Continuo in Finestra di 50m**: Il profilo scorre senza scatti rigidi, in perfetta sintonia con la pedalata.
- **6 Modelli Visivi**: Esperienza personalizzata rispetto a un'unica vista fissa.
- **Zoom Touch Istantaneo**: Passa tra 200m, 1km, 10km, 20km e 50km con un semplice tocco sullo schermo.
- **Grado di Fatica (GF)**: Calcolo scientifico della difficoltà della salita basato sugli algoritmi APM.

---

## Installazione su Karoo 2 e Karoo 3
Basato sull'SDK ufficiale `karoo-ext`, l'installazione **non richiede permessi di root** ed è sicura al 100%.

**Tramite Sideloading (Consigliato per Karoo 3):**
1. Scarica il file `app-release.apk` dall'ultima versione su [GitHub Releases](https://github.com/DAVOE75/ALTGRAPH/releases).
2. Trasferiscilo al tuo Karoo usando l'app ufficiale **Hammerhead Companion** sul tuo smartphone.
3. Una volta installata, ALTGRAPH cercherà automaticamente i futuri aggiornamenti.

**Tramite ADB (Avanzato):**
1. Abilita le Opzioni Sviluppatore e il debug USB sul Karoo.
2. Collega il dispositivo al PC ed esegui: `adb install -r app-release.apk`

---

#### Caratteri

Saira e Oswald sono incluse con la [SIL Open Font License 1.1](app/src/main/assets/fonts/OFL-Saira-Oswald.txt) (Copyright 2020 The Saira Project Authors, Copyright 2016 The Oswald Project Authors). Sono usate senza modifiche, come file di carattere incorporati; il testo della licenza è distribuito con l'app.

#### Licenza

Copyright © 2026 David García Pascual. **Tutti i diritti riservati.** Il codice e le risorse di ALTGRAPH sono opera originale dell'autore e sono pubblicati solo a scopo di consultazione. Non è consentito copiarli, modificarli, ridistribuirli o riutilizzarli in altri progetti senza previa autorizzazione scritta. Vedi [LICENSE](LICENSE). Le funzioni ELITE sono attualmente gratuite e diventeranno a pagamento con abbonamento.

---

## Supporta il progetto

Se trovi utile ALTGRAPH e desideri supportarne lo sviluppo continuo:

<div align="center">
 <a href="https://buymeacoffee.com/hesiox" target="_blank">
 <img src="https://img.shields.io/badge/_Offrimi_un_caffè-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black" alt="Offrimi un caffè" />
 </a>
</div>
