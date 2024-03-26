# # -- coding: utf-8 --

# import csv
# import re

# fichier_texte = 'experimentations/stats.txt'
# fichier_csv = 'experimentations/stats.csv'


# with open(fichier_texte, 'r') as file_texte:
#     lignes_texte = file_texte.readlines()


# with open(fichier_csv, 'w') as file_csv:

#     writer_csv = csv.writer(file_csv)


#     header = ['Algorithme', 'Taille','DesordrePourcentage', 'TempsPris', 'NbInstructions']
#     writer_csv.writerow(header)


#     for ligne in lignes_texte[1:]:
#         # Utiliser une expression régulière pour diviser la ligne sur plusieurs tabulations tout en évitant de découper les valeurs incluses
#         colonnes = re.split('\t+', ligne.strip())


#         writer_csv.writerow(colonnes)

# print("Conversion réussie. Fichier CSV créer")
import csv
import os
import re

repertoire_txt = 'experimentations'  # Le répertoire contenant les fichiers .txt
fichier_csv = 'experimentations/stats.csv'

# Définition de l'en-tête CSV
header = ['Algorithme', 'Taille', 'DesordrePourcentage', 'TempsPris', 'NbInstructions']

# Récupérer la liste des fichiers .txt triés par ordre alphabétique
fichiers_txt_tries = sorted([fichier for fichier in os.listdir(repertoire_txt) if fichier.endswith('.txt')])

# Ouvrir le fichier CSV en mode écriture
with open(fichier_csv, 'w', newline='', encoding='utf-8') as file_csv:
    writer_csv = csv.writer(file_csv)
    writer_csv.writerow(header)  # Écrire l'en-tête CSV une seule fois

    # Parcourir tous les fichiers triés dans le répertoire .txt
    for fichier_texte in fichiers_txt_tries:
        chemin_fichier_texte = os.path.join(repertoire_txt, fichier_texte)

        with open(chemin_fichier_texte, 'r', encoding='utf-8') as file_texte:
            lignes_texte = file_texte.readlines()

        # Parcourir chaque ligne du fichier texte à partir de la deuxième ligne
        for ligne in lignes_texte[1:]:
            # Utiliser une expression régulière pour diviser la ligne sur plusieurs tabulations tout en évitant de découper les valeurs incluses
            colonnes = re.split('\t+', ligne.strip())
            writer_csv.writerow(colonnes)

print("Conversion réussie. Fichier CSV créé")
