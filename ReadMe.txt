###########################Analyse des Algorithmes de Tri###################################
#AYA KHEYAR# RIAD OULMAHDI# SYPHAX FENNOUCH# ALI AZOU

Ce projet a pour objectif d'implémenter et d'analyser plusieurs algorithmes de tri en Java. Le code source est organisé en différents packages représentant les composants principaux du projet.


******* Structure du Projet*******

- `model`: Contient les classes liées à la modélisation des algorithmes et des générateurs de données aléatoires.
- `view`: Contient les classes pour l'interface utilisateur et la visualisation des résultats.
- `utils`: Contient des utilitaires et des classes d'écoute pour la gestion des événements.

*******Packages Principaux*******

## `model`
#algorithms: contientss tous les algorithmes de TRI 
- `Algorithm`: Classe de base représentant un algorithme de tri .
- `BubbleSort`: Implémentation de l'algorithme de tri à bulles .
- `InsertionSort`: Implémentation de l'algorithme de tri par insertion .
- `MergeSort`: Implémentation de l'algorithme de tri fusion .
- `SelectionSort`: Implémentation de l'algorithme de tri selection .

#generators
- `Random_Generator_Optimised`: Générateur de données aléatoires optimisé avec des fonctionnalités de contrôle du pourcentage de désordre.
-'Random_Generator': Générateur de données aléatoires basique.


- `Graph.py`: pour créer des graphiques à partir de données stockées dans un fichier CSV.
- `launch.sh`: pour enregistrer les statistiques, et recupérer les données(taille,pourcentage) puis rediriger la sortie vers le fichier 'stats.txt'
-`generation.sh`: pour executer le fichier launch.sh sur différentes combinaisons de tailles de tableau et de pourcentage de désordre.
- `file.py`: pour convertir le fichier 'txt' en 'csv' 


## `view`
- `
- `BarChart`: Composant d'interface graphique pour visualiser les données triées.
- `GUIAlgorithm`: Interface graphique principale pour visualiser l'exécution des algorithmes.
- `StartPageGUI`: Interface graphique pour sélectionner un algorithme à visualiser.
- `AlgorithmWorker`: Lance un algorithme dans un thread séparé (et pour effectuer des taches sans blocage de l'interface)


*****************************POUR COMPILER**********************************************

##pour les fichiers bash:

./launch.sh
./generation.sh: # A lancer pour generer les fichiers des statistiques #

##Pour les fichiers python:
python3 file.py
python3 Graphe.py

##pour les fichiers java:

positioner vous dans ./src et tappez la commande suivante:
	
	javac -g -d ../build model/*.java model/algorithms/*.java model/generators/*.java utils/*.java

pour éxecuter en mode GUI:

	java -cp ../build view.GUIAlgorithm 





*****************************POUR EXECUTER**********************************************
java -cp "./build" Main

