<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="Logo ALTGRAPH" width="150" />
</p>
# ALTGRAPH (v3.0 EVOLUTION)
<p>Lire en : <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README.md"> English</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_es.md"> Español</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_fr.md"> Français</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_it.md"> Italiano</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_de.md"> Deutsch</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_pt.md"> Português</a></p>

**ALTGRAPH** est une extension professionnelle d'altimétrie et de performance cycliste de nouvelle génération pour les compteurs GPS **Hammerhead Karoo** (Karoo 2 et Karoo 3), développée par **hesiOX** à l'aide du SDK officiel `karoo-ext`.
Elle révolutionne le concept traditionnel de l'altimétrie cycliste en intégrant une **Suite de 7 Modèles de Visualisation Altimétrique 3D**, de la télémétrie biomécanique, une analyse métabolique et des annonces vocales en direct.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="Logo ALTGRAPH" width="350" />
</p>

## VERSION 3.0.55 : MODE COL, NOUVELLES POLICES ET STRATÈGE AMÉLIORÉ

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055.png" alt="Climb mode" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055_b.png" alt="Climb mode on a steeper block" width="270" />
</p>

- **Mode col** (Stratège et Clinomètre) : au début d'un col, les couleurs suivent la pente du bloc actif, avec flash et bip d'entrée, nom et catégorie, barre de progression et bandeau « SOMMET » avec votre temps. Ombre de texte en option. Le nom vient des cols de l'itinéraire, comme le profil du col.
- **Stratège** : choisissez les deux grands chiffres (distance, temps au prochain sommet, temps à l'arrivée, dénivelé, VAM, pente, heure d'arrivée, altitude, distance au sommet).
- **Clinomètre** : échelle en deux parties (haut comprimé), panneau réorganisé en cartes, palette Wahoo à 11 bandes, plaque argentée ALTGRAPH© et longue aiguille masquée derrière l'arc intérieur.
- **Polices** : nouvelle police de données (Saira, Saira Narrow, Oswald, SIL OFL) pour les chiffres de toutes les vues, indépendante de la police du texte.
- **Carte** : l'itinéraire et la ligne de l'Horizon sur la carte utilisent désormais le schéma de couleurs choisi.
- **Horizon** : distance de prédiction de 500 m et autres améliorations du suivi de route.

## VERSION 3.0.54 : SECOND ARC DU CLINOMÈTRE, ARCS LATÉRAUX, ZONES ET HALO

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_3054.png" alt="Clinometer with side arcs" width="270" />
</p>

- **Le double arc est désormais configurable** : l'arc intérieur peut afficher la pente moyenne, la vitesse, la puissance, la fréquence cardiaque ou la cadence, avec deux aiguilles en option.
- **Zones** : fréquence cardiaque en 5 zones selon votre FC max et puissance en 7 zones selon votre FTP, avec la zone affichée "Z3". L'arc de vitesse utilise les couleurs d'un compte-tours (mph en unités impériales).
- **Arcs latéraux** pour l'anneau ouvert, le cercle presque fermé et l'anneau boussole : choisissez une donnée pour chaque côté, avec sa propre échelle, ses couleurs de zone et un pointeur mobile.
- **Halo** : une lueur intérieure douce de la couleur de chaque zone dans les 15 designs, avec curseurs d'intensité et de rayon et option monocolore.
- Interrupteurs pour afficher ou masquer l'échelle du cadran principal et celle des arcs secondaires. Aiguille blanche au fin contour de la couleur de la pente, et le grand chiffre est centré sur ses chiffres.
- **Horizon (sortie libre)** : les blocs du Stratège utilisent les mêmes pentes que la 3D et restent ancrés pendant que vous roulez, le tracé ne reste plus en ligne droite ni sur la rue précédente, les noms de rue changent plus vite et le clinomètre utilise la pente de l'Horizon quand le Karoo indique 0 %.
- Un itinéraire désactivé ne reste plus sur la carte, et le Stratège utilise la police choisie dans Style.

## VERSION 3.0.53 : CLINOMÈTRE, STRATÈGE RENOUVELÉ ET TERRAIN 5 m PLUS INTELLIGENT

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053.png" alt="Stratège d'altimétrie et Clinomètre" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_b.png" alt="Stratège d'altimétrie avec le Clinomètre à double arc" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_c.png" alt="Stratège d'altimétrie avec le Clinomètre thermomètre" width="270" />
</p>

### Clinomètre (nouveau champ ELITE)

Un cadran pour la pente actuelle, comme le compteur d'une voiture mais pour l'inclinaison. Ajoutez le champ **Clinomètre** à un profil de sortie et réglez-le dans **ELITE > Clinomètre** :

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_styles.png" alt="Les 15 designs du Clinomètre" width="640" />
</p>

- **15 designs**, chacun avec sa miniature dans le sélecteur : arc, demi-cercle, anneau ouvert, blocs, arc fin, sans aiguille, cercle presque fermé, double arc (moyenne + actuelle), anneau boussole, thermomètre vertical, profil en direct, zones d'effort, arc avec flèche de tendance, barre horizontale et niveau à bulle.
- **Échelle** : complète (-20 % à +20 %), montées seulement (0 % à 30 %), mixte (-10 % à +25 %) ou la vôtre avec De/À. Les couleurs sont réparties proportionnellement à la plage, avec un rouge intense de 17 % à 25 % et du noir au-delà.
- **Graduations** tous les 1 %, 5 % et 10 %. Les nombres peuvent être tous affichés ou seulement le minimum, 0 et le maximum.
- **Trois champs configurables** dessous : pente actuelle, moyenne et maximale, altitude, dénivelé positif et négatif, distance, vitesse, vitesse moyenne, puissance, fréquence cardiaque et cadence, chacun avec son icône.
- Les couleurs suivent votre schéma de couleurs, la police suit l'onglet Style et le « % » est petit et en exposant, comme dans le graphique 3D.
- Design **Zones d'effort / pentes max. et min.** : sous le chiffre vous pouvez afficher la zone d'effort actuelle (nom et plage), la pente la plus basse et la plus haute du parcours jusqu'ici, les deux, ou rien.
- Si le Karoo ne donne pas de pente (par exemple un simulateur à altitude fixe), le cadran utilise la pente du parcours chargé.

### Stratège d'altimétrie, renouvelé

- Nouvelle mise en page claire : distance restante et temps jusqu'au sommet en grands chiffres, puis les prochains blocs.
- Il suit désormais le **panneau 2D** : taille des blocs, nombre de blocs ou la nouvelle option de **distance totale (« Prochains X m / km »)**. Il fonctionne avec un parcours, avec l'Horizon Tactique et en roulant librement.
- **Où vous êtes** : votre bloc a une fine bordure blanche et s'assombrit à mesure que vous avancez. Avec la balise mobile, les blocs terminés s'assombrissent et le groupe suivant se charge en arrivant au dernier.
- Le **thème du radar** (Oasis, Creuset, Brume, Champ de force) s'applique aux blocs. Les chiffres sont blancs avec un fin contour et une ombre, toujours avec une décimale et un « % » petit et en exposant.
- L'alerte d'attaque est maintenant un bandeau compact qui ne cache plus les données.

### Terrain 5 m plus intelligent avec un parcours chargé

Là où un pack provincial de 5 m couvre le parcours, le profil est affiné avec lui, en conservant l'altitude du parcours sur les ponts et dans les tunnels. Sur le parcours de test, le dénivelé est passé de 802 m à 819 m.

### Horizon Tactique

- Nouvelle option **Privilégier les routes principales** : à un carrefour, la sortie est choisie selon la catégorie de route (principale, secondaire, locale, chemins).
- La taille du sous-bloc propose désormais **Auto** (par défaut) et **20 m**.
- Le repère de carrefour montre un rond-point (○), un croisement (+) ou un doute (?).

### Autres améliorations

- Étiquettes de pente plus grandes dans la vue de col, en utilisant l'espace entre voisines.
- Couleurs de balise naturelles, et le cycliste du radar prend la couleur de la balise.

## VERSION 3.0.50 : COULEURS DE PENTE, RÉGLAGES GROUPÉS ET AMÉLIORATIONS DE L'HORIZON (3.0.30 – 3.0.50)

### Palettes de couleurs de pente

Nouveau sélecteur dans **Style > Styles de profil et couleurs > Palette de couleurs de pente**, avec 11 palettes. Chaque option affiche sa bande de couleurs dans la liste déroulante. Il s'applique au profil 3D, à la barre d'itinéraire, à la carte, à l'en-tête et à la visionneuse de cols. L'échelle classique d'AltGraph reste la valeur par défaut.

Chaque bande va de gauche à droite d'une descente raide à un mur (plus de 17 %). Les petits chiffres au-dessus indiquent la pente (%) de chaque couleur :

| Palette | Couleurs | Style |
|---|---|---|
| **AltGraph** (par défaut) | <img src="art/schemes/altgraph.svg?v=2" width="330" alt="AltGraph" /> | L'échelle classique |
| **Wahoo** | <img src="art/schemes/wahoo.svg?v=2" width="240" alt="Wahoo" /> | Inspirée de Wahoo : gris, verts, jaune, orange et bordeaux |
| **Viridis** | <img src="art/schemes/viridis.svg?v=2" width="270" alt="Viridis" /> | Adaptée au daltonisme |
| **Magma** | <img src="art/schemes/magma.svg?v=2" width="270" alt="Magma" /> | Effet lave |
| **Turbo** | <img src="art/schemes/turbo.svg?v=2" width="270" alt="Turbo" /> | Arc-en-ciel vif |
| **Cividis** | <img src="art/schemes/cividis.svg?v=2" width="270" alt="Cividis" /> | Adaptée au daltonisme |
| **Alpenglow** | <img src="art/schemes/alpenglow.svg?v=2" width="270" alt="Alpenglow" /> | Coucher de soleil alpin |
| **Océan à feu** | <img src="art/schemes/ocean-fire.svg?v=2" width="270" alt="Océan à feu" /> | Descentes froides, montées chaudes |
| **Terrain** | <img src="art/schemes/terrain.svg?v=2" width="270" alt="Terrain" /> | Aspect de carte physique |
| **Néon** | <img src="art/schemes/neon.svg?v=2" width="270" alt="Néon" /> | Look de compteur moderne |
| **Ambre monochrome** | <img src="art/schemes/amber.svg?v=2" width="270" alt="Ambre monochrome" /> | Sobre et élégant |

### Réglages plus clairs

* Chaque onglet (Style, 3D, 2D, VAM, Pro et Elite) est organisé en **groupes repliables** : cartes de couleur avec icône, résumé de leurs options et flèche. Disponible dans les six langues.
* Le fond blanc des graphiques se trouve désormais dans *Styles de profil et couleurs*.

### En-tête 3D et données Karoo

* Huit données Karoo de plus pour l'en-tête 3D : dénivelé, pente, puissance normalisée, altitude, vitesse, distance, W/kg et puissance moyenne. Sans itinéraire, puissance, fréquence cardiaque et cadence sont aussi disponibles. Sans valeur, « -- » s'affiche.
* Corrigé : la vitesse moyenne restait à 0. Elle utilise désormais sa propre moyenne en mouvement lorsque Karoo ne la fournit pas.
* Option pour arrondir les pentes du graphique 3D à des nombres entiers (désactivée par défaut, une décimale).
* En-tête : l'unité ne chevauche plus le titre, fins séparateurs entre colonnes, plus d'étiquettes de distance négatives, grands chiffres sans chevauchement avec les polices XL/XXL et nouvelle taille XXL.

### Graphiques

* Axe vertical automatique avec préréglages, marge inférieure de 5 %, animation plus rapide et sélecteur d'exagération verticale (de x5 à x40).
* Lignes de séparation de blocs optionnelles, option pour masquer les lignes de cote (le texte reste), profil 2D plat optionnel et boutons de zoom configurables par graphique.
* Visionneuse de cols : les étiquettes de distance de l'axe X ne se chevauchent plus et les hachures du mur de braquet sont plus propres.
* Profil TV 2D : les textes s'adaptent à l'espace sans déborder ni se chevaucher, le titre « Liste des cols » disparaît et les noms de sommets sont placés dès qu'il y a de la place.

### Horizon tactique (sans itinéraire)

* Corrections : après des demi-tours à 180° sur la même route, ronds-points traités comme à sens unique, route prévue coupée sur de très courts segments (le 0 % devant sur les lignes droites) et vue bloquée à 500 m.
* La distance prédictive est séparée du zoom, avec une option pour aligner le zoom sur le radar. C'est la vue par défaut, et un appui sur le graphique passe aux distances plus courtes puis recommence. Options de 1 à 10 km, plus 15 et 20 km.
* Alertes sans itinéraire, boutons de déplacement, balise à 20 %, nom de rue de secours et ligne prévue sur la carte avec toute la distance prédictive.
* Après la fin d'un itinéraire chargé, ou si vous le quittez par un détour, la vue revient à l'Horizon tactique jusqu'à ce que vous le rejoigniez.

### Itinéraires

* **Itinéraire parcouru en sens inverse** (option de Karoo) : distances, dénivelé et cols sont maintenant réinitialisés correctement.
* Distance de la sortie prise depuis Karoo et progression réinitialisée sur les itinéraires circulaires.
* Plus de défilement continu avec la balise fixe, et meilleure reconnaissance des sorties de rond-point et de la continuation sur la route principale.

### Terrain à 5 m

<p align="center">
 <img src="art/terrain_5m_vs_30m.png?v=1" alt="La même route de 3 km échantillonnée sur une grille de 30 m et de 5 m" width="900" />
</p>

**La même route avec deux résolutions de grille.** Une coupe de 3 km du modèle MDT05 : la grille de 30 m (la résolution habituelle par défaut) transforme la route en grandes marches et gomme les petites montées et descentes, alors que la grille de 5 m suit le terrain réel. Dans le détail de 600 m, la grille de 30 m s'écarte jusqu'à 1,7 m du terrain de 5 m, et de 0,4 m en moyenne sur toute la coupe (la grille de 5 m sert de référence : cela mesure le détail perdu à 30 m, pas la précision absolue). La grille de 30 m de la figure est calculée à partir des mêmes données MDT05 : seule la résolution change.

* L'index des provinces est inclus et visible hors ligne ; il contient désormais Grenade, Guadalajara, Huelva et Huesca.

---

## VERSION 3.0.29 : HORIZON TACTIQUE, CARTE SANS ITINÉRAIRE ET TERRAIN À 5 m DANS TOUTE L'ESPAGNE

* **En-tête 3D sans itinéraire** : vous pouvez maintenant choisir la vitesse actuelle et la vitesse moyenne, en plus du dénivelé, de la distance, de l'altitude et des pentes. Les options se trouvent dans **PRO > En-tête 3D sans itinéraire**.
* **Road Horizon amélioré** : reconnaissance plus fiable de la rue sous le cycliste aux carrefours, dans les rues connectées et là où les données sont rares, avec maintien de la rue actuelle et meilleure récupération hors carte.
* **Ligne prévue sur la carte** : sans itinéraire chargé, elle affiche la route prévue colorée selon la pente. Elle peut être activée ou désactivée, avec un dégradé doux, depuis **PRO**.
* **Itinéraires chargés** : ils continuent de fonctionner comme navigation, avec leur tracé, leurs cols et la superposition sur la carte.
* **Terrain à 5 m** : disponible pour 22 provinces : A Coruña, Albacete, Alicante, Almería, Asturies, Badajoz, Barcelone, Biscaye, Burgos, Cantabrie, Castellón, Ceuta, Ciudad Real, Cuenca, Cáceres, Cadix, Cordoue, Madrid, Murcie, Valence, Alava et Ávila.

---

## VERSION 3.0.27 : HORIZON TACTIQUE (ROAD HORIZON) ET TERRAIN À 5 m POUR L'ESPAGNE
Les dernières versions ajoutent la prévision de la route devant vous quand aucun itinéraire n'est chargé, un terrain plus précis et les outils pour le gérer.

### Horizon tactique (Road Horizon) : prévision sans itinéraire

* Affiche le profil d'élévation de la route devant vous quand aucun itinéraire n'est chargé, dans la vue 3D et dans le radar altimétrique. Il suit la route sur laquelle vous roulez grâce aux cartes hors ligne du Karoo et à un modèle de terrain, et dessine les kilomètres suivants avec les couleurs de pente habituelles.
* Utilise les mêmes modes de balise que les itinéraires : balise fixe à 20 % de la fenêtre (20 % derrière vous, 80 % devant) ou balise mobile avec sauts de page. La grille de blocs reste ancrée à la route, donc les pourcentages et les couleurs ne changent pas pendant que vous avancez.
* Carrefours : quand la suite est incertaine, le profil continue de se dessiner. Choisissez la règle suivie : gauche, tout droit, droite ; la rue du même nom ; ou le plus petit virage. Un « ? » optionnel indique où commence la supposition, et si vous quittez la route, le calcul se refait tout seul.
* Reconnaît la route sur laquelle vous êtes à partir de votre trajectoire récente, quel que soit le sens dans lequel elle est dessinée dans les données de la carte, et préfère la plus proche. Préférence optionnelle pour les pistes cyclables. Les ponts et les tunnels sont dessinés plats, et les ronds-points prennent la sortie qui prolonge votre direction.
* Des messages clairs au lieu d'un profil plat trompeur : pas de carte hors ligne, aucune route détectée ou pas de données de terrain.
* Calibre les altitudes avec le baromètre, affiche un niveau de « confiance du terrain » et peut apprendre de petites corrections à partir de vos propres sorties.
* Options dans l'**onglet PRO** (carte Horizon tactique) : zoom de l'horizon (par pas de 500 m jusqu'à 30 km), taille des sous-blocs (50, 100, 250 ou 500 m), lissage du terrain, cap à l'arrêt, où l'afficher (radar, 3D ou les deux), alerte de forte montée, pente maximale et un bouton de réinitialisation. Chaque option a une courte description et respecte les unités métriques ou impériales.
* Ne s'applique qu'aux sorties libres : avec un itinéraire chargé, tout fonctionne comme avant.

### Terrain à 5 m par province (Espagne)

* Terrain optionnel à la résolution de 5 m, issu du **MDT05** de l'Instituto Geográfico Nacional (CNIG), installé province par province depuis l'onglet PRO. Le sélecteur apparaît quand la carte d'Espagne (`spain.map`) se trouve dans les cartes hors ligne du Karoo.
* Disponibles maintenant : Alicante, Almería, Murcia et Valence. D'autres provinces sont ajoutées progressivement. Vous pouvez supprimer une province à tout moment pour libérer de la place, et là où aucune n'est installée, le terrain à 30 m est utilisé.
* Lors de tests sur environ 58 km de sorties enregistrées autour d'Alicante, l'erreur typique du dénivelé prévu sur les 500 m suivants est passée d'environ 2,3 m à moins de 1 m. Les résultats peuvent varier dans d'autres régions.
* Données de terrain : Obra derivada de MDT05 CC-BY 4.0 scne.es (Instituto Geográfico Nacional).

### Gestion du terrain

* Le terrain à 30 m se télécharge en Wi-Fi (et, si vous l'autorisez, en données mobiles) pour la zone autour de vous, avec un rayon de 10 à 210 km. Le bouton « Télécharger le terrain » devient vert quand tout est là.
* Supprimez le terrain téléchargé d'un seul bouton, ou laissez AltGraph supprimer celui que vous n'utilisez plus après 30, 60, 90 ou 180 jours.
* Le terrain est enregistré dans le dossier propre à AltGraph, il ne demande donc aucune autorisation de stockage.

### Zoom et commandes

* Zoom avant et zoom arrière sont disponibles comme actions supplémentaires du Karoo, pour les télécommandes capables de les déclencher (le Karoo réserve ses propres boutons au changement de page).
* Le radar altimétrique suit toujours le zoom de la carte, et le 3D Global peut suivre en option le zoom du radar.
* Zoom selon la vitesse en option pour les itinéraires chargés : de 250 m à faible vitesse jusqu'à 5 km à grande vitesse.

### Test avec une sortie enregistrée

* Un bouton de l'onglet PRO rejoue un fichier GPX et indique quelle part de la route et des altitudes prévues correspond à la sortie réelle.

---

## VERSION 3.0 : ÉVOLUTION

La version 3.0 rend AltGraph plus simple à régler, plus lisible au soleil et plus utile sur la route.

* **Modèles de réglages** (onglet Style) : Montagne, Plat et gravel, Course et Épuré appliquent d'un coup un ensemble d'options visuelles. Le modèle choisi reste marqué tant que tu ne modifies rien. Ils ne touchent jamais à ton FTP, ton poids, la licence, les alertes vocales ni la transmission. Inclut « Réinitialiser les réglages visuels ».
* **Fond blanc et style Affiche** : graphiques sur fond blanc et un style Affiche (corps noir, lignes de bloc dorées, barre d'échelle latérale) ; boutons de zoom et textes de la vue des cols adaptés au mode clair.
* **Échelle verticale ajustée au tronçon visible** (optionnel) : le profil s'adapte aux altitudes visibles (médiane sur 3 points, marge en haut, règle du niveau de la mer, hystérésis) et affiche l'exagération verticale (p. ex. `14x`).
* **Filtre des points d'intérêt** : un interrupteur principal ouvre la liste des types Hammerhead (poste de ravitaillement, distributeur, bar, café, point de vue, eau, cave viticole…). Le filtre se base sur le vrai type du point, pas sur son nom.
* **Prochain ravitaillement** (optionnel) : distance jusqu'au prochain point d'eau, de ravitaillement, de nourriture, café, magasin, station-service ou bar de ton parcours.
* **Heure d'arrivée estimée et rythme de dénivelé** (optionnels) : arrivée calculée avec ta vitesse moyenne en mouvement, et dénivelé par heure.
* **Vue des cols** : note de difficulté optionnelle (proche de l'indice Fiets) et résumé vocal au sommet avec ton temps, la pente moyenne et la VAM.
* **Radar altimétrique** : respecte les coins arrondis du Karoo, la bande de gauche est remplie avec le parcours déjà roulé, la portion parcourue est assombrie avec ses pourcentages, le % reste visible même si un tronçon est plus long que l'écran et la pente maximale est placée là où elle se produit.
* **En-tête 3D plus flexible** : le nom du parcours et les pentes (actuelle, moyenne et maximale) sont des interrupteurs distincts ; barre d'échelle optionnelle, texte de pente en noir sur jaune et orange (optionnel) et lignes des épingles lisibles sur fond blanc.
* **Détails** : boutons de zoom et de changement de page plus petits, arrondis et alignés ; plus d'étiquettes « OASIS » ; séparation des blocs continue.
* **Dénivelé cumulé plus fiable** : le dénivelé utilisé par les paliers et le résumé vocal filtre le bruit et la dérive lente du baromètre (une montée ne compte qu'au-delà de 2 m).
* **Unités métriques ou impériales** (onglet Style) : les textes des graphiques, du radar, de la vue des cols, du profil TV 2D et du panneau passent en pieds et en miles. Les annonces vocales suivent aussi les unités choisies.
* **Légende d'échelle des blocs optionnelle** : le texte « Chaque bloc = X / Chaque sous-bloc = Y » sous le graphique 3D peut être masqué, et le profil gagne alors cet espace (le modèle Épuré la masque).

---

## VERSION 2.8 : BALISE PERSONNALISABLE, TRANSMISSION ET VITESSE RECOMMANDÉE

* **Balise du cycliste en 3D global** : positionnement exact par distance (sans décalage) et options de taille, forme (cercle, losange, flèche) et couleur dans le panneau.
* **Vitesse recommandée** : calculée selon la pente à votre position exacte et votre **transmission** (plateaux et pignons configurables dans l'onglet 3D). Le visualiseur de cols affiche « Rec. ⚙ XxY » selon la pente moyenne du col.
* **Nouvelle icône de cycliste KGhost** : blanche avec bord noir intérieur pour le rival virtuel, remplissage rouge et bord rouge intense pour le cycliste ; flèche plus fine et plus courte.
* **Nouvelles valeurs par défaut** : rotation TV 2D et mise en évidence des montées activées ; barre de puissance, barre en perspective isométrique, barre d'énergie et segments Strava désactivés.
* Libellé « Barre de zone d'entraînement » traduit dans les 6 langues.
* **Comportement de la balise en 3D** : choisissez une balise fixe (à 20 %, le graphique défile ; par défaut) ou une balise mobile avec saut de page. Les blocs sont ancrés à l'itinéraire : leurs pourcentages et couleurs ne changent plus pendant la progression.
* **Distance de l'itinéraire** : totale et restante sur le graphique 3D. Si vous masquez le rapport conseillé, le profil descend et gagne en hauteur.
* **Profil plus lisible (optionnel)** : fusionne les blocs voisins de même couleur (Non / Auto selon le zoom / Toujours) et masque les pourcentages dans une plage (ex. de -2 à 2).
* **Étiquette de pente « Épurée » (optionnel)** : grand chiffre blanc sans cadre, avec un fin contour extérieur et une ombre, et un petit % comme un symbole de degré. Utilise votre police ; s'applique au 3D global et au visualiseur de cols.
* **Améliorations 3D** : les étiquettes de pente restent au-dessus de l'ombrage du tronçon parcouru, l'étiquette grandit avec le zoom, la règle affiche les distances des sous-blocs avec un zoom élevé et les lacets ont une petite ligne verticale sur le graphique.
* **Carte** : la superposition de pente et son lissage se redessinent quand vous changez le réglage.
* **Version 2.9.2** : le rapport conseillé utilise la pente réelle juste devant le cycliste (sans décalage avec les blocs) ; sans en-tête, l'indicateur de rapport passe sous le zoom et le graphique descend et grandit ; « Parcours/Reste » est plus grand, sous la ligne d'altitude et avec votre police ; les pourcentages des blocs déjà parcourus sont atténués ; nouvelle option pour fusionner les blocs voisins dans une marge de pente (0 = désactivé, le bloc utilise la moyenne et sa couleur).
* **Version 2.9.3** : rapport conseillé selon l'effort (cadence cible : montées 70-85, plat 85-95, descentes 90-100 tr/min ; vitesse estimée avec FTP, poids et FC) ; dénivelé total et restant à côté de « Parcours/Reste », avec option gauche ou droite ; le pourcentage de chaque bloc tient toujours dans le profil ; indicateur de rapport sous le zoom aussi en paysage, avec le graphique plus bas.
* **Version 2.9.4** : correction des boutons de zoom et de page de la vue globale 3D (les boutons de page recouvraient le zoom) ; boutons de page plus petits et de la même taille que le cercle affiché ; redessin immédiat à chaque appui.
* **Version 2.9.5** : le dénivelé à côté de « Parcours/Reste » devient optionnel (désactivé par défaut) et les données remontent sur la ligne des boutons de zoom ; la règle affiche plus de décimales (9,95 km) ; les routes parcourues deux fois sont dédoublées sur la carte (aller et retour, chacun d'un côté).
* **Version 2.9.6** : les boutons de zoom remontent en haut dès que « Afficher les données dans l'en-tête » est désactivé, même si « Afficher la pente maximale » reste cochée.
* **Version 2.9.7** : alerte de col (une bannière pendant la sortie 400 m avant chaque montée avec son nom, sa longueur, sa pente et sa catégorie), panneau en mode sombre et clair avec interrupteur soleil/lune, une seule FTP partagée par toute l'application et des réglages mieux organisés. L'option inachevée du virtual pacer a été supprimée.
* **Versions 2.9.8 à 2.9.10** : meilleure lisibilité au soleil dans le **Profil TV 2D** : ligne restante en blanc très contrasté, ligne verticale du cycliste limitée à la hauteur du profil, dénivelé parcouru et restant, placement intelligent des étiquettes km/dénivelé restants et liste des cols avec marque ✓.
* **Version 2.9.11** : la liste des cols descend en mode vertical pour ne plus coller au titre.
* **Versions 2.9.13 à 2.9.16** (corrections) : sur les parcours aller-retour par la même route, le tronçon correspondant au sens de la marche est choisi (plus de saut vers le tronçon retour tant que tu montes encore, et le profil ne s'inverse plus) ; au chargement d'un autre parcours, il ne reste plus de cols ni de lignes de carte du parcours précédent ; dans le Profil TV 2D vertical, les étiquettes horizontales de km et de dénivelé sont bornées aux deux extrémités et la mini-carte utilise toute la largeur quand il n'y a pas de cols.
* **Version 2.9.17** : nouvelle option **fond blanc** des graphiques ; étiquettes horizontales de km et de dénivelé dans le Profil TV 2D vertical ; corrections de mise en page du panneau dans toutes les langues ; la police et la taille choisies s'appliquent à tout le profil 3D ; ombrage directionnel du relief.
* **Version 2.9.18** : nouvelle option **échelle verticale ajustée au tronçon visible** (profil 3D, désactivée par défaut) : la forme du terrain reste visible aux zooms courts. Elle est optionnelle car, à certains zooms, une pente de 1,5 % peut ressembler à un col de montagne.
* **Version 2.9.19** : nouveau style **Affiche** pour le fond blanc (corps noir, lignes de bloc dorées et chiffres de pente blancs) ; boutons de zoom et textes de la vue des cols adaptés au mode clair ; la portion déjà parcourue est assombrie en mode Classique et éclaircie en mode Affiche ; dans l'en-tête 3D, le nom du parcours et les pentes (actuelle, moyenne et maximale) sont des interrupteurs distincts ; dans le profil 2D, les valeurs restantes n'ont plus de signe moins.
* **Version 2.9.20** : finitions du style Affiche : lignes de séparation des blocs continues dans tous les modes ; boutons de zoom plus petits, arrondis et translucides avec les symboles centrés ; boutons de changement de page à la hauteur du zoom ; le nom du parcours ajuste la position du zoom, de l'engrenage et des boutons de page.
* **Version 2.9.21** : barre d'échelle latérale dans le style Affiche ; flèches de vent plus éloignées du ruban ; la cote du sommet remplace celle du bloc quand elles coïncident ; étiquettes de pente du fond blanc classique avec remplissage blanc, bordure noire et ombre sombre.
* **Version 2.9.22** : affinements de l'axe ajusté : le sommet reste toujours dans le graphique, règle du niveau de la mer, hystérésis de 20 %, constantes réglables et étiquette d'**exagération verticale** (p. ex. `14x`) ; remplissage plat des blocs (sans voile) sur le fond blanc classique ; plus d'étiquettes « OASIS » dans le profil des cols.
* **Version 2.9.23** : l'axe ajusté utilise un filtre médian et laisse de l'air en haut (les données occupent 70 % de la hauteur, facteur vertical 15, minimum 30 m) ; **texte de pente en noir sur jaune et orange** (optionnel) ; **barre d'échelle latérale** optionnelle pour le graphique d'itinéraire 3D et le profil des cols (activée par défaut) ; les lignes des épingles sont noires avec bordure blanche sur fond blanc ; **filtre des points d'intérêt** avec un interrupteur principal qui ouvre la liste des types Hammerhead (poste de ravitaillement, distributeur, bar, café, point de vue, eau, cave viticole…).

---

## VERSION 2.3 : ALERTES VOCALES DE TYPE DE SURFACE (GRAVIER / VTT / ASPHALTE) & CHOIX DE VOIX

Dans la version 2.3, AltGraph enrichit le **Copilote Vocal** avec la reconnaissance du type de surface et une personnalisation audio avancée :

* **Annonces des Secteurs de Surface (Gravier / Sentier / Asphalte)** :
  * Détection automatique des changements de revêtement via les POIs/waypoints du parcours (`gravel`, `grava`, `ripio`, `sterrato`, `kies`, `trail`, `sendero`, `mtb`, `singletrack`, `asfalto`, `asphalt`, `road`, `paved`).
  * Annonce vocale anticipée à l'entrée du secteur indiquant le type de revêtement et la distance exacte jusqu'au prochain changement. Exemple : *"Entrée dans un secteur de gravier, pendant 2,4 kilomètres"* ou *"Entrée dans un secteur de sentier, pendant 800 mètres"*.
  * Interrupteur indépendant dans le menu **ELITE > Copilote Vocal**.
* **Sélecteur de Voix Féminine / Masculine** :
  * Permet de choisir dans les paramètres du Copilote entre une voix féminine ou masculine.
* **Précision & Synchronisation Acoustique Accrues** :
  * Déclenchement au millimètre des annonces de sommet (500m et 100m) en temps réel et sans délai.
  * Correction des alertes de position et de dépassement face au rival virtuel (Ghost).
  * Traduction et vocalisation complètes dans les 6 langues (Français, Espagnol, Anglais, Allemand, Italien, Portugais).

---

## VERSION 2.2 : COPILOTE VOCAL ALTIMÉTRIQUE PROFESSIONNEL (AUDIO BLUETOOTH)

> [!NOTE]
> **Prérequis audio sur Karoo 2 et Karoo 3** : Le haut-parleur/buzzer interne des appareils Hammerhead Karoo est conçu au niveau matériel uniquement pour émettre des bips système à volume fixe (radars et navigation). Pour entendre les annonces de synthèse vocale (Text-to-Speech) du Copilote, **il est impératif de connecter un appareil audio Bluetooth** (écouteurs, écouteurs à conduction osseuse type Shokz ou mini-enceinte Bluetooth sur le guidon). Dès la connexion Bluetooth établie, le système Karoo activera automatiquement le réglage du volume multimédia.

Dans la version 2.2, AltGraph intègre un système complet d'**alertes vocales audibles (Voice Copilot)** géré en arrière-plan via Bluetooth et disponible dans la section **ELITE** :

* **Annonces de Cols et Sommets** :
  * Annonce vocale à l'approche du pied du col avec le nom du col, la distance d'ascension, la pente moyenne et la catégorie officielle.
  * Progression de l'ascension : annonce à chaque kilomètre gravi avec indication du pourcentage de pente instantané.
  * Double annonce au sommet : alerte d'approche à 500 mètres et rappel final à 100 mètres de la bascule.
* **Alerte de Durcissement de Pente** :
  * Analyse le parcours à venir et prévient lorsque la section suivante dépasse le seuil de pente moyen configuré par le cycliste (réglable à 6%, 7%, 8%, 9%, 10% ou 12%). Exemple : *"La pente se durcit : prochains 500 mètres à 10.4 pour cent de moyenne."*
* **Détection de Replats et Zones de Récupération** :
  * Signale lorsqu'un passage raide s'adoucit pour permettre de récupérer et caler son braquet.
* **Murs et Rampes Extrêmes** :
  * Avertissement précoce à l'approche de rampes de 15% ou plus pour anticiper le changement de vitesse.
* **Virages en Épingle (Apex Cues)** :
  * Alertes vocales à l'approche des lacets serrés présentant une forte rupture de pente.
* **Paliers de Dénivelé Positif Cumulé** :
  * Annonce vocale franchissant chaque palier de dénivelé gravi (tous les 250m ou 500m) accompagnée de l'altitude actuelle.
* **Résumé Périodique de Sortie** :
  * Annonce vocale personnalisable (tous les 3, 5, 10, 15 ou 20 km) résumant la distance parcourue, la vitesse moyenne et le dénivelé cumulé.
* **Alerte de Cadence Basse en Montée** :
  * Signal préventif lorsque la cadence de pédalage descend sous les 60 tr/min dans les pentes supérieures à 8%.
* **Alerte de Réserve Anaérobie W'bal** :
  * Avertissement prioritaire lorsque le réservoir anaérobie descend sous les 20% pour éviter la panne sèche.
* **Radio-Course KGhost (Écart et Dépassement)** :
  * Annonce périodique de l'écart métrique et temporel par rapport au cycliste virtuel (Ghost), configurable tous les 500m, 1 km, 2 km ou 5 km.
  * Détection immédiate de prise de tête ou de dépassement par le rival.
* **Points d'Eau (POIs)** :
  * Alerte sonore à moins de 150 mètres des fontaines et points d'eau renseignés sur le parcours.
* **Fidélité Acoustique et Gestion Audio Intelligente** :
  * Tonalité préalable d'attention (Pre-Chime) : réveille immédiatement les oreillettes Bluetooth pour ne jamais tronquer le début des phrases.
  * Débit vocal équilibré (0.95x) pour une clarté optimale par vent fort.
  * Moteur TextToSpeech natif avec atténuation douce de la musique (audio ducking) et priorisation intelligente de la file d'attente.

---

## VERSION 1.1.0 ELITE : COLS DE MONTAGNE DÉFINIS PAR L'UTILISATEUR (POIs)

L'innovation tant attendue pour le cyclotourisme et la haute compétition : **définir avec une précision métrique les vrais cols de montagne et empêcher les algorithmes automatiques de diviser un col en deux à cause de faux-plats ou de replats intermédiaires**.

### Comment ça marche ?
1. **Détection par POIs sur votre tracé (Komoot, Strava, RideWithGPS ou Karoo Dashboard)** :
 - Point de départ : `DEBUT: NomDuCol` ou `INICIO: NomDuCol` (ex: `DEBUT: Col du Galibier`).
 - Point sommital : `SOMMET: NomDuCol` ou `CIMA: NomDuCol` (ex: `SOMMET: Col du Galibier`).
 - *Ou Sommet unique* : Si vous placez uniquement `SOMMET: Alpe d'Huez`, AltGraph retrouve automatiquement le pied naturel du col dans la vallée.
2. **Catégorisation Officielle et Forcée** :
 - **Automatique selon barème Vuelta / APM** : AltGraph calcule la distance, le dénivelé positif, la pente moyenne et attribue la catégorie officielle (4e, 3e, 2e, 1re ou Hors Catégorie / HC).
 - **Catégorie Forcée Manuelle** : Indiquez la catégorie entre crochets (ex: `SOMMET: Galibier [HC]`, `[1C]`, ou `[2C]`) et le système l'applique directement.
3. **Prévalence Absolue** :
 - Vos cols personnalisés **remplacent et annulent les cols détectés automatiquement**, unifiant les replats et affichant le vrai nom sur la **Vue Cols**, le **Profil TV 2D** et la **Barre de Route**.
4. **Persistance par Parcours et Catalogue Global GPS (Style Dashboard)** :
 - **Au niveau du parcours** : Le col reste sauvegardé pour l'itinéraire actif, rechargé immédiatement lors des prochaines sorties même sans POIs d'origine.
 - **Au niveau du catalogue Global GPS** : Enregistré avec ses coordonnées géographiques précises de départ et sommet, activant automatiquement le col sur tout autre parcours empruntant les mêmes routes !
5. **Icônes Cyclistes Redessinées** :
 - Nouvelles icônes vectorielles aérodynamiques typées contre-la-montre / triathlon, agrandies pour une lisibilité parfaite dans la barre d'alertes.

## NOUVELLE INTÉGRATION : WIDGET KGHOST DANS LE RADAR ALTIMÉTRIQUE (v1.0.85 ELITE)

Dans les Fonctions Radar Elite, vous pouvez désormais activer l'**Écart [KGhost](https://github.com/lockevod/KGhost)**, affichant en temps réel sur la barre d'alertes du Radar Altimétrique le duel face au coureur virtuel (Ghost) :
- **Rendu Visuel Double Professionnel** : Cycliste réel en rouge bordeaux et cycliste Ghost en gris clair métallisé avec ombrage subtil, reliés par une flèche dynamique pointant vers le leader.
- **Positionnement Tactique en Temps Réel** : Si vous menez, votre cycliste s'affiche en tête (à droite en horizontal ou en haut en vertical). Si le Ghost est devant, il prend la tête visuelle.
- **Métriques en Direct** : Écart précis en temps et distance en temps réel (ex. `+4:46 / +3.7 km`).
- **Alternance Intelligente** : Cycle fluide de 4 secondes entre le widget du Ghost et les alertes de cols/murs.
- **Remerciements et Collaboration Spéciale** : Cette fonctionnalité est le fruit de la collaboration étroite entre **AltGraph** et l'application [**KGhost**](https://github.com/lockevod/KGhost) pour Hammerhead Karoo. Nécessite l'application [**KGhost**](https://github.com/lockevod/KGhost) installée, dont nous remercions chaleureusement l'équipe pour leur coopération.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_kghost_settings.png" width="230" alt="Réglage Écart KGhost dans Radar Elite" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_kghost_radar.png" width="230" alt="Widget KGhost sur Radar Altimétrique" />
</p>

## VERSION 1.0.78: PROFIL TV 2D (ELITE)

- **Profil TV 2D (Nouveauté ELITE)** : Nouveau champ de données visuel qui reproduit les profils altimétriques des retransmissions télévisées des Grands Tours (Tour de France, Giro, Vuelta). Il dessine la silhouette de l'étape et remplit dynamiquement en temps réel la zone parcourue avec votre couleur néon favorite (**Jaune Tour de France**, **Rose Giro d'Italia**, **Rouge La Vuelta**, Vert Classiques, Cyan ou Blanc Pur).
- **Détection des Cols et Liste Centrée** : Marquage des cols en gris clair contrasté sur le profil et sur la mini-carte de parcours, avec titre centré et détails complets (catégories, distances et pourcentages moyens).
- **Rotation Paysage 90°** : Réglage exclusif dans le menu Elite pour pivoter le graphique à 90° et profiter d'une largeur visuelle maximale sur Karoo.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/rutapuritoTV.png" width="500" alt="Profil TV Blanc" />
</p>
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv.png" width="250" alt="Profil TV Jaune" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv1.png" width="250" alt="Profil TV Rose" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltvve.png" width="250" alt="Profil TV Rouge" />
</p>

## VERSION 1.0.44: PACING DYNAMIQUE & DÉGRADÉS FLUIDES

- **Power Guide / Pacing (Nouveauté ELITE)** : Système de gestion d'effort intelligent intégré au Radar Altimétrique. Basé sur votre FTP, Altgraph calcule en temps réel les watts idéaux pour chaque portion du col et affiche des alertes stratégiques à l'écran (` CIBLE : 240W` ou ` POUSSEZ : 300W`). Votre propre directeur sportif sur le guidon !
- **Dégradés Fluides (Nouveauté ELITE)** : Option pour adoucir les transitions visuelles entre blocs de pourcentages différents sur le Radar Altimétrique.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_smooth_gradients_v2.png" width="400" alt="Dégradés Fluides" /></p>

## VERSION 1.0.43: TEXTURES DE TERRAIN (GRAVEL/VTT)

- **Texturation de Surface (Nouveauté ELITE)** : Option pour appliquer des textures de terrain sur le ruban 3D (motifs de gravier et sentiers superposés au dénivelé).

## STABILITÉ, RÉSOLUTION ET MOTEUR DE SUIVI (v1.0.10 - v1.0.40)

- **Résolution Personnalisable** : Choix forcé de la résolution du Radar (**20m, 50m, 100m, 150m, 300m, 500m ou 1km**).
- **Moteur de Suivi GPS Blindé** : Réécriture complète de l'algorithme d'interpolation sur polyline, éliminant tout saut au km 0.
- **Traductions Natives** : 100% traduit en français, anglais, espagnol, italien, allemand et portugais.

## VERSION 1.0.9: HISTOGRAMME DES ZONES DE PENTE ELITE

- **Zones de Pente (Histogramme %)** : Visualisez le pourcentage de temps et de distance passé dans chaque zone de difficulté (de la descente aux pentes extrêmes >17%).

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_gradient_zones.png" width="300" alt="Zones de Pente" /></p>

## VERSION 1.0.5: ÉCHELLE DYNAMIQUE ET TRACÉ COUPLÉ

| Parcours Coloré | Détail des Rampes | Vue d'un Col |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors.png" width="220" alt="Parcours 1" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_2.png" width="220" alt="Parcours 2" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_3.png" width="220" alt="Col" /> |

## VERSION 1.0.0: RADAR ALTIMÉTRIQUE & EXPÉRIENCE PRO

### Radar Altimétrique (Superposition Carte 3D)
Superpose le relief du terrain directement sur votre carte de navigation Karoo.
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_radar_altimetrico.png" width="400" alt="Radar Altimetrique" />
</p>

## Captures d'Écran sur Karoo 3

| Panneau Style | Menu Sélection | Dashboard Complet |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_settings_estilo.png" width="220" alt="Style" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_data_selection.png" width="220" alt="Sélection" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_dashboard_completo.png" width="220" alt="Dashboard" /> |

| Altimétrie 3D (200m) | Altimétrie 3D (1km) | Altimétrie 3D (10km) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile.png" width="220" alt="3D 200m" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_1km.png" width="220" alt="3D 1km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_10km.png" width="220" alt="3D 10km" /> |

| Altimétrie 3D (20km) | Altimétrie 3D (200km) | Visionneuse de Cols (3e Cat) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_20km.png" width="220" alt="3D 20km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_200km.png" width="220" alt="3D 200km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer.png" width="220" alt="Visionneuse 3e Cat" /> |

| Visionneuse de Cols (HC) | Visionneuse (Isométrique) | GPS Isométrique (Global) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_especial.png" width="220" alt="Visionneuse HC" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_iso.png" width="220" alt="Visionneuse Iso" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_gps.png" width="220" alt="GPS Iso" /> |

---

## Suite de 6 Modèles Altimétriques Révolutionnaires
1. ** Classique 3D** : Biseau 3D élégant, ombrage doux 0-15% et étiquettes nettes.
2. ** Horizon Isométrique** : Vue cockpit en perspective avec faisceau lumineux dynamique.
3. ** Oasis et Creusets Tactiques** : Repérage des replats de récupération (` OASIS`) et alertes de murs raides (` MUR`).
4. ** Champ de Force et Fatigue** : Lignes de tension gravitationnelle et ligne de rythme VAM.
5. ** Monolithe d'Obsidienne** : Cristal d'obsidienne sombre avec cœur de plasma éclatant.
6. ** Carte Isométrique Globale** : Vue aérienne 3D réelle construite depuis les coordonnées GPS.

### Échelle de Pente à Haute Visibilité

| Pente | Couleur | Teinte | Sensation / Terrain |
| :--- | :---: | :--- | :--- |
| **≤ -10.0%** | | Bleu marine foncé | Descente très raide |
| **-10.0% à -5.0%** | | Bleu foncé | Descente soutenue |
| **-5.0% à -2.0%** | | Bleu moyen | Descente modérée |
| **-2.0% à < 0.0%** | | Bleu céleste | Faux-plat descendant |
| **0.0% à 3.0%** | | Vert forêt intense | Plat / Faux-plat montant |
| **3.0% à 5.0%** | | Jaune vif | Montée modérée |
| **5.0% à 8.0%** | | Orange intense | Montée soutenue |
| **8.0% à 10.0%** | | Orange brique | Rampe difficile |
| **10.0% à 13.0%** | | Rouge intense | Mur exigeant |
| **13.0% à 17.0%** | | Grenat foncé | Mur extrême |
| **> 17.0%** | | Noir de jais | Pente extrême (>17%) |

### Architecture Zero-Allocation pour Karoo 3
* Moteur de rendu sans allocation mémoire : zéro pause du Garbage Collector (GC).
* Réutilisation fluide des tampons Bitmap et Canvas.

---

## ALTGRAPH vs Climber Natif du Karoo
ALTGRAPH ne remplace pas le Climber natif, mais offre une **perspective graphique enrichie** :
- **Avance Continue en Fenêtre de 50m** : Le relief défile avec fluidité au rythme de votre pédalage.
- **6 Modèles Graphiques** : Multiples représentations visuelles adaptées à chaque pratique.
- **Zoom Tactile Instantané** : Basculez entre 200m, 1km, 10km, 20km et 50km d'une simple pression.
- **Degré de Fatigue (GF)** : Indice scientifique de difficulté calculé selon les coefficients APM.

---

## Installation sur Karoo 2 et Karoo 3
Développé sur le SDK officiel `karoo-ext`, l'installation ne requiert **aucun root** et est 100% sécurisée.

**Via Sideloading (Recommandé sur Karoo 3) :**
1. Téléchargez `app-release.apk` depuis les [Releases GitHub](https://github.com/DAVOE75/ALTGRAPH/releases).
2. Transférez le fichier via l'application officielle **Hammerhead Companion** sur votre smartphone.
3. Une fois installée, ALTGRAPH vérifie automatiquement les futures mises à jour.

**Via ADB (Avancé) :**
1. Activez les options de développement et le débogage USB sur votre Karoo.
2. Connectez l'appareil au PC et lancez : `adb install -r app-release.apk`

---

#### Polices

Saira et Oswald sont incluses sous la [SIL Open Font License 1.1](app/src/main/assets/fonts/OFL-Saira-Oswald.txt) (Copyright 2020 The Saira Project Authors, Copyright 2016 The Oswald Project Authors). Elles sont utilisées sans modification, comme fichiers de police intégrés ; le texte de la licence est livré avec l'application.

#### Licence

Copyright © 2026 David García Pascual. **Tous droits réservés.** Le code et les ressources d'ALTGRAPH sont l'œuvre originale de l'auteur et sont publiés à titre de consultation uniquement. Il est interdit de les copier, modifier, redistribuer ou réutiliser dans d'autres projets sans autorisation écrite préalable. Voir [LICENSE](LICENSE). Les fonctions ELITE sont actuellement gratuites et deviendront payantes par abonnement.

---

## Soutenir le projet

Si vous appréciez ALTGRAPH et souhaitez encourager son développement continu :

<div align="center">
 <a href="https://buymeacoffee.com/hesiox" target="_blank">
 <img src="https://img.shields.io/badge/_Offrez--moi_un_café-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black" alt="Offrez-moi un café" />
 </a>
</div>
