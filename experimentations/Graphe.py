import sys
import os
import csv
import matplotlib.pyplot as plt
from datetime import datetime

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
            
            if algorithme not in algorithmes:
                algorithmes[algorithme] = {'tailles_listes': [], 'temps_pris_liste': [], "Nb_Instructions_liste":[], 'pourcentage_desordre': []}
                
            algorithmes[algorithme]['tailles_listes'].append(taille_liste)
            algorithmes[algorithme]['temps_pris_liste'].append(temps_pris)
            algorithmes[algorithme]['Nb_Instructions_liste'].append(nb_instuctions)
            algorithmes[algorithme]['pourcentage_desordre'].append(pourcentage_desordre)
    
    return algorithmes

def creer_figures_par_desordre(algorithmes, output_path, algorithme_filtre=None):
    # Récupérer les pourcentages de désordre 
    pourcentages_desordre = set()
    for data in algorithmes.values():
        pourcentages_desordre.update(data['pourcentage_desordre'])
    pourcentages_desordre = sorted(pourcentages_desordre)

    # Pour chaque pourcentage de désordre on créer une figure 
    for pourcentage in pourcentages_desordre:
        #c'est pour créer une figure avec deux sous-graphiques (temps pris et NbInstructions)
        fig, axes = plt.subplots(2, 1, figsize=(15, 17))  

        for algorithme, data in algorithmes.items():
            if algorithme_filtre is not None and algorithme != algorithme_filtre:
                continue
            
            if pourcentage in data['pourcentage_desordre']:
                indices = []
                for i, p in enumerate(data['pourcentage_desordre']):
                    if p == pourcentage:
                        indices.append(i)
                
                # Temps pris
                axes[0].plot([data['tailles_listes'][i] for i in indices], [data['temps_pris_liste'][i] for i in indices], marker='o', linestyle='-', label="{}".format(algorithme))
                #c'est pour forcer les graduations de l'axe x à utiliser les tailles de liste exactes
                axes[0].set_xticks([data['tailles_listes'][i] for i in indices])
                axes[0].set_xticklabels([str(data['tailles_listes'][i]) for i in indices])

                 
                # Nombre d'instructions
                axes[1].plot([data['tailles_listes'][i] for i in indices], [data['Nb_Instructions_liste'][i] for i in indices], marker='x', linestyle='--', label="{}".format(algorithme))
                #c'est pour forcer les graduations de l'axe x à utiliser les tailles de liste exactes
                axes[1].set_xticks([data['tailles_listes'][i] for i in indices])
                axes[1].set_xticklabels([str(data['tailles_listes'][i]) for i in indices])

        fig.suptitle('Performance des algorithmes pour un désordre de {}%'.format(pourcentage))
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
        
        # Enregistrer la figure au lieu de l'afficher
        if algorithme_filtre is not None:
            nom_fichier = "{}/{}_{}_{}.png".format(output_path, algorithme_filtre, pourcentage, date_heure)
        else:
            nom_fichier = "{}/{}_{}.png".format(output_path, pourcentage, date_heure)


        fig.savefig(nom_fichier)
        plt.close(fig)  # Fermer la figure pour libérer la mémoire

if __name__ == "__main__":
    #récuperer le premier argument passé dans le build.xml
    chemin = sys.argv[1]
    fichier_csv = '{}/stats.csv'.format(chemin)
    algorithme_filtre = None

    if len(sys.argv) > 2:
        algorithme_filtre = sys.argv[2]
   
    output_path = '{}/images/{}'.format(chemin,algorithme_filtre)  # chemin de sortie pour enregistrer les images
    # Vérifier si le dossier de sortie existe, sinon le créer
    if not os.path.exists(output_path):
        os.makedirs(output_path)
    donnees_algorithmes = lire_donnees_csv(fichier_csv)
    creer_figures_par_desordre(donnees_algorithmes, output_path, algorithme_filtre)
