# # # -- coding: utf-8 --
import csv
import os
import re
import sys

if len(sys.argv) > 1:
    # Récupérer le premier argument
    stats_dir = sys.argv[1]
    print("Premier argument:", stats_dir)
else:
    print("Aucun argument passé à la commande.")

repertoire_txt = 'experimentations/{}'.format(stats_dir) 
fichier_csv = 'experimentations/stats.csv'

# Définition de les entête CSV
header = ['Algorithme', 'Taille', 'DesordrePourcentage', 'TempsPris', 'NbInstructions', 'Generator']

# Récupérer la liste des fichiers .txt triés par ordre alphabétique
fichiers_txt_tries = sorted([fichier for fichier in os.listdir(repertoire_txt) if fichier.endswith('.txt')])


with open(fichier_csv, 'w', newline='', encoding='utf-8') as file_csv:
    writer_csv = csv.writer(file_csv)
    writer_csv.writerow(header)  # Écrire l'en-tête CSV une seule fois

    for fichier_texte in fichiers_txt_tries:
        chemin_fichier_texte = os.path.join(repertoire_txt, fichier_texte)

        with open(chemin_fichier_texte, 'r', encoding='utf-8') as file_texte:
            lignes_texte = file_texte.readlines()

        for ligne in lignes_texte[1:]:
            # Utiliser une expression régulière pour diviser la ligne sur plusieurs tabulations tout en évitant de découper les valeurs incluses
            colonnes = re.split('\t+', ligne.strip())
            writer_csv.writerow(colonnes)

print("Conversion réussie. Fichier CSV créé")

