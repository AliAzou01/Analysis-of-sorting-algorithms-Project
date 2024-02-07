import csv
import re

fichier_texte = 'stats.txt'
fichier_csv = 'stats.csv'

# Lire les lignes du fichier texte
with open(fichier_texte, 'r') as file_texte:
    lignes_texte = file_texte.readlines()

# Ouvrir le fichier CSV en mode écriture
with open(fichier_csv, 'w', newline='') as file_csv:
    # Créer un objet writer CSV
    writer_csv = csv.writer(file_csv)

    # Écrire l'en-tête dans le fichier CSV
    header = ['Algorithme', 'Taille','DesordrePourcentage', 'TempsPris', 'NbInstructions']
    writer_csv.writerow(header)

    # Parcourir chaque ligne du fichier texte (en commençant à la deuxième ligne, car la première est l'en-tête)
    for ligne in lignes_texte[1:]:
        # Utiliser une expression régulière pour diviser la ligne sur plusieurs tabulations tout en évitant de découper les valeurs incluses
        colonnes = re.split('\t+', ligne.strip())

        # Écrire les colonnes dans le fichier CSV
        writer_csv.writerow(colonnes)

print(f"Conversion réussie. Fichier CSV créé à : {fichier_csv}")

