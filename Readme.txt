-Analyse des algorithmes de tri
-Membres du groupe:
	-OULMAHDI riad (N°ETD: 22112014)
	-FENNOUCH Syphax (N°ETD: 2212270)
	-KHEYAR Aya (N°ETD: 22309769)
	-AZOU Ali (N°ETD: 22212179)
	

Ce projet fournit des outils nécessaires à l'analyse des algorithmes de tri. Il comprend des fonctionnalités de compilation, d'exécution de tests, de génération de documentation et d'exécution d'expérimentations.

============Utilisation============

Pour utiliser ce projet, suivez ces instructions :

    Clonez le dépôt sur votre machine locale. *en remplacent LOGIN dans l'url par votre login*

	==>git clone https://LOGIN@forge.info.unicaen.fr/git/syphax_ali_riad_aya

    Accédez au répertoire du projet.


	==>cd syphax_ali_riad_aya

    Utilisez Apache Ant pour exécuter les cibles désirées. Quelques cibles disponibles incluent :

    clean : Supprimer les anciens répertoires de construction et de distribution.
    compile : Compiler les sources Java.
    run_tests : Exécuter les tests.
    javadoc : Générer la documentation JavaDoc API.
    run_bash : Exécuter des scripts Bash.
    run_experimentations : Exécuter des expérimentations en utilisant des scripts Python.
    run_gui : Lancer l'interface graphique.
    run_graph : Exécuter des expérimentations générant des graphiques.
    run_tests : Lancer les differents tests existant sur le projet. 

============Structure du Projet============

    docs : Contient la documentation du projet.
    dist : Stocke les distributions binaires.
    src : Contient les fichiers source Java.
    experimentations : Contient les scripts d'expérimentations et les répertoire des images des graphiques et des fichiers de statistiques.
    build : Contient les classes Java compilées.
    lib : Contient les bibliothèques requises.

============Configuration============

    app.name : Nom de l'application.
    app.version : Version de l'application.
    javac.encoding : Encodage pour la compilation Java.
    D'autres propriétés définissent les chemins de répertoire et les paramètres de compilation.

============Dépendances============

    JUnit : 4.13.2
    Hamcrest Core : 1.3

Assurez-vous que ces dépendances sont disponibles dans le répertoire lib avant de compiler ou d'exécuter des tests.
============Exécution des Tests============

	Exécutez la commande suivante pour exécuter les tests :

		==>ant run_tests

============Génération de la Documentation============

	Générez la documentation JavaDoc API avec :

		==>ant javadoc


============Exécution des Expérimentations============

	Exécutez des expérimentations avec :

		==>ant run_experimentations (exécute le fichier generation.sh qui générera les fichiers .txt des statistiques puis les convertira en .csv).
		==>ant run_graph (générer les images des graphes correspondants aux différents résultats d'exécution des algorithmes).
		
		*Pour voir le Graphique d'un algorithme bien spécifié il faut:
			1-se mettre dans le dossier experimentation
			2-taper la commande suivante: "python3 Graphe.py . <nom de l'algorithme>" (par exemple "python3 Graphe.py . SelectionSort") en resepctant la casse!!.
		
		
		*

============Lancement de l'Interface Graphique============

	Lancez l'interface graphique avec :

		==>ant run_gui


