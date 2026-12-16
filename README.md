<div align="center">

#  Analyse des algorithmes de tri

**Visualiser, mesurer et comparer 11 algorithmes de tri, de l'animation pas à pas au benchmark sur 290 000 éléments.**

![Java](https://img.shields.io/badge/Java-Swing-ED8B00?logo=openjdk&logoColor=white)
![Ant](https://img.shields.io/badge/Build-Apache%20Ant-A81C7D?logo=apacheant&logoColor=white)
![JUnit](https://img.shields.io/badge/Tests-JUnit%204.13-25A162?logo=junit5&logoColor=white)
![Python](https://img.shields.io/badge/Analyse-Python%20%2B%20Matplotlib-3776AB?logo=python&logoColor=white)
![Bash](https://img.shields.io/badge/Bench-Bash-4EAA25?logo=gnubash&logoColor=white)

*Projet personnel, 2024*

</div>

---

## En bref

Quel algorithme de tri choisir, et dans quelles conditions ? Ce projet répond à la question par l'expérience, avec trois outils :

| | |
|---|---|
|  **Visualiseur interactif** | Une interface Swing anime chaque étape du tri sous forme d'histogramme, met en évidence les deux éléments comparés ou échangés, et affiche en direct le nombre de comparaisons et le temps d'exécution. |
|  **Générateurs de données** | Quatre générateurs produisent des tableaux aux profils différents : aléatoire avec un **pourcentage de désordre contrôlé**, inversé, à valeurs répétées, presque trié avec une valeur mal placée. |
|  **Banc d'essai automatisé** | Une chaîne Bash → Java → Python exécute les 11 algorithmes sur des milliers de configurations, agrège les mesures en CSV et trace les courbes de performance. |

<p align="center">
  <img src="ressources%20Latex/GUI/startpage.png" width="48%" alt="Page d'accueil : choix de l'algorithme, du générateur, de la taille et du désordre" />
  <img src="ressources%20Latex/GUI/GUI.png" width="48%" alt="Visualisation du tri en cours, avec les barres comparées en rouge et en bleu" />
</p>

---

## Algorithmes implémentés

| Famille | Algorithme | Complexité moyenne | Particularité de l'implémentation |
|---|---|---|---|
| Quadratiques | **Bubble Sort** | O(n²) | Arrêt anticipé si aucun échange pendant une passe |
| | **Cocktail Sort** | O(n²) | Bubble Sort bidirectionnel |
| | **Selection Sort** | O(n²) | Nombre de comparaisons fixe, quel que soit l'ordre initial |
| | **Insertion Sort** | O(n²) | Très rapide sur des données presque triées |
| À écart (gap) | **Shell Sort** | ~O(n^1.5) | Suite d'écarts de Knuth (h = 3h + 1) |
| | **Comb Sort** | ~O(n²/2^p) | Facteur de réduction de l'écart de 1,3 |
| Diviser pour régner | **Merge Sort** | O(n log n) | Récursif, stable |
| | **Quick Sort** | O(n log n) | **Pivot aléatoire**, pour éviter le pire cas sur les données déjà triées |
| Tas | **Heap Sort** | O(n log n) | En place, sans mémoire supplémentaire |
| Sans comparaison | **Counting Sort** | O(n + k) | Linéaire quand l'intervalle des valeurs est borné |
| | **Radix Sort** | O(d·(n + 10)) | Base 10, tri par comptage sur chaque chiffre |

Tous héritent d'une classe abstraite commune, [`Algorithm`](src/model/algorithms/Algorithm.java), qui mesure le temps (`System.nanoTime`), compte les comparaisons et publie chaque changement d'état aux observateurs.

## Générateurs de données

| Générateur | Contenu produit | Ce qu'il permet de tester |
|---|---|---|
| `RandomGenerator` | Permutation de `0..n-1` avec **x % d'éléments déplacés** | La sensibilité au degré de désordre |
| `ReversedGenerator` | `n, n-1, …, 1` | Le pire cas de nombreux tris |
| `RepeatedGenerator` | Motif `0,1,2,3,4` répété | Le comportement face aux doublons |
| `MisplacedValueGenerator` | Tableau trié avec **une seule** valeur hors de place | Le meilleur cas des tris adaptatifs |

**Le désordre contrôlé.** [`RandomGenerator`](src/model/generators/RandomGenerator.java) part d'un tableau trié et applique des permutations aléatoires qui ne remettent jamais un élément à sa place d'origine. Il calcule d'abord le nombre minimal d'échanges nécessaires (`désordre × n / 200`), puis ne recalcule le désordre réel qu'au moment utile. Le générateur atteint ainsi la cible à ±3 % près sans parcourir le tableau à chaque échange.

---

## Architecture

Le projet suit le patron **MVC**, avec un mécanisme d'observateurs écrit à la main :

```
src/
├── model/
│   ├── algorithms/     # Algorithm (abstraite) + 11 implémentations
│   ├── generators/     # Generator (abstraite), interface ArrayGenerator + 4 générateurs
│   └── Main.java       # Point d'entrée « benchmark » (ligne de commande)
├── view/
│   ├── StartPageGUI    # Choix de l'algorithme, du générateur, de la taille, du désordre
│   ├── GUIAlgorithm    # Fenêtre de visualisation, observatrice de l'algorithme
│   ├── BarChart        # Rendu de l'histogramme (JPanel + Graphics2D)
│   └── AlgorithmWorker # SwingWorker : le tri tourne hors du thread graphique
├── utils/              # ModeleEcoutable / EcouteurModele : le patron Observateur
└── tests/              # Tests JUnit des algorithmes et des générateurs
```

- **Observateur** : chaque échange déclenche `fireChangement()`, puis `GUIAlgorithm.modelMisAJour()` redessine l'histogramme. Le modèle ne connaît pas la vue.
- **Exécution asynchrone** : le tri s'exécute dans un `SwingWorker`, l'interface reste donc réactive pendant l'animation.
- **Rythme adaptatif** : la pause entre deux images dépend de la taille du tableau, pour que les petits tableaux restent lisibles à l'œil.

### Chaîne d'expérimentation

```
 generation.sh ──► launch.sh ──► java model.Main <taille> <désordre> <générateur>
      │                                   │
      │  boucle tailles × générateurs     │  exécute les 11 algos sur le même tableau
      │  × désordres (20, 50, 60, 90 %)   ▼
      │                         stats_<date>/stats_N.txt   (rotation automatique des fichiers)
      ▼
 txtToCsv.py ──► stats.csv ──► Graphe.py ──► images/<Algo|AllAlgorithems>/*.png
```

Chaque campagne est rangée dans un dossier horodaté (`stats_AAAA-MM-JJ_HH-MM-SS`), et les graphiques portent la date dans leur nom : une nouvelle campagne n'écrase jamais la précédente.

---

## Quelques résultats

Le dépôt contient le jeu de données complet d'une campagne de **plus de 3 h 30** ([`experimentations/stats.csv`](experimentations/stats.csv)) : 2 300 mesures, des tableaux de 2 000 à **290 000 éléments**, sur les 4 générateurs.

**Tableau aléatoire à 50 % de désordre, n = 290 000 :**

| Algorithme | Temps | Comparaisons |
|---|---:|---:|
| Heap Sort | **0,032 s** | 9,8 M |
| Comb Sort | 0,046 s | 2,5 M ¹ |
| Merge Sort | 0,057 s | 5,3 M |
| Insertion Sort | 10,4 s | 11,8 Md |
| Selection Sort | 32,7 s | 42,0 Md |
| Bubble Sort | 119,9 s | 42,0 Md |

¹ Comb Sort ne compte que les comparaisons suivies d'un échange.

> **Bubble Sort est environ 2 000 fois plus lent que Merge Sort** sur le même tableau. Sur un tableau inversé, Insertion Sort passe de 10 s à **38 s**, alors que Merge Sort ne bouge pas (0,04 s) : la complexité théorique se lit directement dans les mesures.

<p align="center">
  <img src="experimentations/images/AllAlgorithems/RandomGenerator_90.0_2903_1647.png" width="80%" alt="Temps et nombre de comparaisons de tous les algorithmes selon la taille du tableau, à 90 % de désordre" />
</p>

D'autres graphiques sont disponibles dans [`experimentations/images/`](experimentations/images/), et l'analyse complète, algorithme par algorithme, se trouve dans le [rapport du projet](Rapport_Algorithhme_de_tris.pdf).

---

## Installation et utilisation

### Prérequis

- **JDK 11+** et **Apache Ant**
- **Python 3** avec `matplotlib` (`pip install matplotlib`), pour les graphiques
- Un shell **Bash** (Linux, macOS ou WSL), pour les campagnes d'expérimentation
- JUnit 4.13.2 et Hamcrest 1.3 sont fournis dans [`lib/`](lib/)

### Démarrage rapide

```bash
git clone https://github.com/AliAzou01/Analysis-of-sorting-algorithms-Project.git
cd Analysis-of-sorting-algorithms-Project
ant run_gui
```

Choisissez un algorithme, un générateur, une taille (entre 50 et 300 éléments pour bien voir l'animation) et un pourcentage de désordre, puis cliquez sur **Start Sorting**.

### Cibles Ant

| Commande | Effet |
|---|---|
| `ant compile` | Compile les sources dans `build/` |
| `ant run_gui` | Lance l'interface graphique |
| `ant run_tests` | Exécute les tests JUnit (rapports dans `build/test-reports/`) |
| `ant javadoc` | Génère la documentation API dans `dist/docs/api/` |
| `ant run_experimentations` | Lance une campagne complète, puis la convertit en `stats.csv` |
| `ant run_graph` | Trace les graphiques de tous les algorithmes depuis `stats.csv` |
| `ant clean` | Supprime `build/`, `dist/`, **et `experimentations/stats.csv`** |

>  `run_gui` et `run_experimentations` dépendent de `dist`, qui appelle `clean`. Sauvegardez `stats.csv` avant de les lancer si vous voulez le conserver.

### Graphique d'un seul algorithme

```bash
cd experimentations
python3 Graphe.py . QuickSort     # le nom respecte la casse de la classe Java
```

### Benchmark manuel

```bash
ant compile
java -cp build model.Main 10000 50 RandomGenerator
# Générateurs : RandomGenerator | ReversedGenerator | RepeatedGenerator | MisplacedValueGenerator
```

Les plages de tailles et de désordres se règlent en tête de [`experimentations/generation.sh`](experimentations/generation.sh).

---

## Tests

Les tests JUnit ([`src/tests/`](src/tests/)) vérifient :

- que les algorithmes (Bubble, Insertion, Merge, Selection et Shell Sort) trient correctement un tableau vide, déjà trié, non trié, avec des doublons et à valeurs toutes identiques, en petite et en grande taille ;
- que `RandomGenerator` atteint le **pourcentage de désordre demandé** dans la tolérance prévue et calcule correctement le désordre réel ;
- que `ReversedGenerator` et `MisplacedValueGenerator` produisent bien la structure attendue.

---

## Limites connues et pistes d'amélioration

- **Biais dans le benchmark.** Dans [`Main.java`](src/model/Main.java), les 11 algorithmes reçoivent le même tableau, mais `CombSort` le trie *en place*. Shell, Radix, Cocktail, Count et Quick Sort, exécutés après lui, reçoivent donc un tableau déjà trié, et leurs mesures dans `stats.csv` ne sont pas comparables aux autres. La correction consiste à faire travailler `CombSort` sur une copie, puis à relancer la campagne.
- **Quick Sort et les doublons.** La partition de Lomuto dégénère sur `RepeatedGenerator` (O(n²), récursion profonde). Une partition à trois voies réglerait le problème.
- **Mesures uniques.** Chaque point correspond à une seule exécution. Une phase de *warm-up* de la JVM et une moyenne sur plusieurs essais réduiraient le bruit.
- **Couverture des tests.** Les tests ne couvrent que 5 des 11 algorithmes. Il suffirait d'ajouter les 6 autres à la liste de `AlgorithmsTest`.
- **Comptage des comparaisons.** Le comptage n'est pas homogène d'un algorithme à l'autre (Comb Sort, tris sans comparaison). Séparer « comparaisons » et « échanges » rendrait les courbes plus parlantes.

---

## Documentation

-  [Rapport complet (PDF)](Rapport_Algorithhme_de_tris.pdf) : fonctionnement détaillé de Counting et Radix Sort, diagrammes de classes UML, analyse des résultats
- 🎤 [Présentation de mi-parcours](Presentation_05_02_2024/Presentation_mi_parcours_Projet_2_L3_2024_.pdf)
-  Javadoc : `ant javadoc`, puis ouvrir `dist/docs/api/index.html`
-  Sources LaTeX du rapport : [`ressources Latex/`](ressources%20Latex/)

---

## Auteur

**Ali Azou**, [@AliAzou01](https://github.com/AliAzou01)

Projet conçu et développé de janvier à mars 2024 : algorithmes, générateurs, interface graphique, chaîne d'expérimentation et rapport.
