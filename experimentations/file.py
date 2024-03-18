# -*- coding: utf-8 -*-

import csv
import re

fichier_texte = 'experimentations/stats.txt'
fichier_csv = 'experimentations/stats.csv'


with open(fichier_texte, 'r') as file_texte:
    lignes_texte = file_texte.readlines()


with open(fichier_csv, 'w') as file_csv:

    writer_csv = csv.writer(file_csv)


    header = ['Algorithme', 'Taille','DesordrePourcentage', 'TempsPris', 'NbInstructions']
    writer_csv.writerow(header)


    for ligne in lignes_texte[1:]:
        # Utiliser une expression régulière pour diviser la ligne sur plusieurs tabulations tout en évitant de découper les valeurs incluses
        colonnes = re.split('\t+', ligne.strip())


        writer_csv.writerow(colonnes)

print("Conversion réussie. Fichier CSV créer")

