import sys
import os
import csv
import matplotlib.pyplot as plt
from datetime import datetime
from collections import Counter

# Fonction pour lire les données à partir du fichier CSV
def lire_donnees_csv(nom_fichier):
    algorithmes = {}
    with open(nom_fichier, newline='') as csvfile:
        reader = csv.DictReader(csvfile)
        for row in reader:
            algorithme = row['Algorithme']
            taille_liste = int(row['Taille'])
            temps_pris = float(row['TempsPris'])
            nb_instuctions = int(row['NbInstructions'])
            pourcentage_desordre = float(row['DesordrePourcentage'])
            generator_list = (row['Generator'])
            
            if algorithme not in algorithmes:
                algorithmes[algorithme] = {'tailles_listes': [], 'temps_pris_liste': [], "Nb_Instructions_liste":[], 'pourcentage_desordre': [], 'generator_list': []}
                
            algorithmes[algorithme]['tailles_listes'].append(taille_liste)
            algorithmes[algorithme]['temps_pris_liste'].append(temps_pris)
            algorithmes[algorithme]['Nb_Instructions_liste'].append(nb_instuctions)
            algorithmes[algorithme]['pourcentage_desordre'].append(pourcentage_desordre)
            algorithmes[algorithme]['generator_list'].append(generator_list)
    
    return algorithmes

def creer_figures_par_desordre(algorithmes, output_path, algorithme_filtre=None):

    pourcentage_sans_doublant=[]

    for pourcentage in algorithmes['BubbleSort']['pourcentage_desordre']:
        if pourcentage not in pourcentage_sans_doublant:
                pourcentage_sans_doublant.append(pourcentage)

    for pourcentage1 in pourcentage_sans_doublant:
        if pourcentage1 != 0.0:
            fig, axes = plt.subplots(2, 1, figsize=(15, 17))  
            for algorithme,data in algorithmes.items():
                if algorithme_filtre is not None and algorithme != algorithme_filtre:
                    continue
                i=0
                indices = []
                for pourcentage2 in data['pourcentage_desordre']:
                    if pourcentage1 == pourcentage2:
                        indices.append(i)
                    i+=1
                # Temps pris
                axes[0].plot([data['tailles_listes'][i] for i in indices], [data['temps_pris_liste'][i] for i in indices], marker='o', linestyle='-', label="{}".format(algorithme))

                # Sélectionnez six valeurs entre le maximum et le minimum des tailles de liste
                min_size = min(data['tailles_listes'][i] for i in indices)
                max_size = max(data['tailles_listes'][i] for i in indices)
                interval = (max_size - min_size) / 9
                x_ticks = [int(min_size + interval * i) for i in range(10)]

                axes[0].set_xticks(x_ticks)
                axes[0].set_xticklabels([str(x) for x in x_ticks])


                # Nombre d'instructions
                axes[1].plot([data['tailles_listes'][i] for i in indices], [data['Nb_Instructions_liste'][i] for i in indices], marker='x', linestyle='--', label="{}".format(algorithme))

                # Sélectionnez six valeurs entre le maximum et le minimum des tailles de liste
                axes[1].set_xticks(x_ticks)
                axes[1].set_xticklabels([str(x) for x in x_ticks])

            fig.suptitle('Performance des algorithmes pour un désordre de {}%'.format(pourcentage1))
            axes[0].set_title('Temps pris par algorithme en fonction de la taille de la liste')
            axes[0].set_xlabel('Taille de la liste')
            axes[0].set_ylabel('Temps pris (seconds)')
            axes[0].legend()

            axes[1].set_title('Le Nombre d\'instructions par algorithme en fonction de la taille de la liste')
            axes[1].set_xlabel('Taille de la liste')
            axes[1].set_ylabel('NbInstructions')
            axes[1].legend()

            # Ajouter la date et l'heure au nom du fichier
            now = datetime.now()
            date_heure = now.strftime("%d%m_%H%M")
            # Enregistrer la figure
            generator="RandomGenerator"
            if algorithme_filtre is not None:
                nom_fichier = "{}/{}_{}_{}_{}.png".format(output_path, algorithme_filtre, generator, pourcentage1, date_heure)
            else:
                nom_fichier = "{}/{}_{}_{}.png".format(output_path, generator, pourcentage1, date_heure)

            fig.savefig(nom_fichier)
            plt.close(fig)  # Fermer la figure pour libérer la mémoire


##########################################################################

    generator_sans_doublant=[]
    for generator in algorithmes['BubbleSort']['generator_list']:
        if generator not in generator_sans_doublant:
            generator_sans_doublant.append(generator)

    for generator1 in generator_sans_doublant:
        if generator1 !="RandomGenerator":
            fig, axes = plt.subplots(2, 1, figsize=(15, 17))  
            for algorithme,data in algorithmes.items():
                if algorithme_filtre is not None and algorithme != algorithme_filtre:
                    continue
                i=0
                indices = []
                for generator2 in data['generator_list']:
                    if generator1 == generator2:
                        indices.append(i)
                    i+=1

                # Temps pris
                axes[0].plot([data['tailles_listes'][i] for i in indices], [data['temps_pris_liste'][i] for i in indices], marker='o', linestyle='-', label="{}".format(algorithme))

                # Sélectionnez six valeurs entre le maximum et le minimum des tailles de liste
                min_size = min(data['tailles_listes'][i] for i in indices)
                max_size = max(data['tailles_listes'][i] for i in indices)
                interval = (max_size - min_size) / 9
                x_ticks = [int(min_size + interval * i) for i in range(10)]

                axes[0].set_xticks(x_ticks)
                axes[0].set_xticklabels([str(x) for x in x_ticks])



                  # Nombre d'instructions
                axes[1].plot([data['tailles_listes'][i] for i in indices], [data['Nb_Instructions_liste'][i] for i in indices], marker='x', linestyle='--', label="{}".format(algorithme))

                # Sélectionnez six valeurs entre le maximum et le minimum des tailles de liste
                axes[1].set_xticks(x_ticks)
                axes[1].set_xticklabels([str(x) for x in x_ticks])

            fig.suptitle('Graphe de visualisation des algorithmes avec le generateur {}'.format(generator1))##
            axes[0].set_title('Temps pris par algorithme en fonction de la taille de la liste')
            axes[0].set_xlabel('Taille de la liste')
            axes[0].set_ylabel('Temps pris (seconds)')
            axes[0].legend()

            axes[1].set_title('Le Nombre d\'instructions par algorithme en fonction de la taille de la liste')
            axes[1].set_xlabel('Taille de la liste')
            axes[1].set_ylabel('NbInstructions')
            axes[1].legend()

            # Ajouter la date et l'heure au nom du fichier
            now = datetime.now()
            date_heure = now.strftime("%d%m_%H%M")
            # Enregistrer la figure
            pourcentage=0
            if algorithme_filtre is not None:
                nom_fichier = "{}/{}_{}_{}_{}.png".format(output_path, algorithme_filtre, generator1, pourcentage, date_heure)
            else:
                nom_fichier = "{}/{}_{}_{}.png".format(output_path, generator1, pourcentage, date_heure)

            fig.savefig(nom_fichier)
            plt.close(fig)  # Fermer la figure pour libérer la mémoire
    

if __name__ == "__main__":
    chemin = sys.argv[1]
    fichier_csv = '{}/stats.csv'.format(chemin)
    algorithme_filtre = None

    if len(sys.argv) > 2:
        algorithme_filtre = sys.argv[2]
    if(algorithme_filtre == None):
        output_path = '{}/images/{}'.format(chemin, "AllAlgorithems")  # chemin de sortie 
    else:
        output_path = '{}/images/{}'.format(chemin, algorithme_filtre)  # chemin de sortie pour enregistrer les images
    if not os.path.exists(output_path):
        os.makedirs(output_path)
    donnees_algorithmes = lire_donnees_csv(fichier_csv)
    creer_figures_par_desordre(donnees_algorithmes, output_path, algorithme_filtre)
