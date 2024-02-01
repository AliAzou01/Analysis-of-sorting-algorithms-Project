
import csv
import matplotlib.pyplot as plt

# Fonction pour lire les données à partir du fichier CSV
def lire_donnees_csv(nom_fichier):
    algorithmes = {}
    
    with open(nom_fichier, newline='') as csvfile:
        reader = csv.DictReader(csvfile)
        print (reader)
        for row in reader:
            algorithme = row['Algorithme']
            taille_liste = int(row['Taille'])
            #print (taille_liste)
            #print(f"La taille est de:{taille_liste}")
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


def creer_figures_par_desordre(algorithmes):
    # Récupérer les pourcentages de désordre 
    pourcentages_desordre = set()
    for data in algorithmes.values():
        pourcentages_desordre.update(data['pourcentage_desordre'])
    pourcentages_desordre = sorted(pourcentages_desordre)

    # Pour chaque pourcentage de désordre on créer une figure 
    for pourcentage in pourcentages_desordre:
        fig, axes = plt.subplots(2, 1, figsize=(15, 17))  #c'est pour créer une figure avec deux sous-graphiques (temps pris et NbInstructions)

        for algorithme, data in algorithmes.items():
            if pourcentage in data['pourcentage_desordre']:
                indices = []
                for i, p in enumerate(data['pourcentage_desordre']):
                    if p == pourcentage:
                        indices.append(i)
                
                # for i in indices:
                #     print(data['temps_pris_liste'][i]) 
                
                #print(data['temps_pris_liste'][i] for i in indices)
                # Temps pris
                axes[0].plot([data['tailles_listes'][i] for i in indices], [data['temps_pris_liste'][i] for i in indices], marker='o', linestyle='-', label=f"{algorithme}")

                #c'est pour forcer les graduations de l'axe x à utiliser les tailles de liste exactes
                axes[0].set_xticks([data['tailles_listes'][i] for i in indices])
                axes[0].set_xticklabels([str(data['tailles_listes'][i]) for i in indices])


                for i in indices:
                    print(data['Nb_Instructions_liste'][i]) 
                # Nombre d'instructions
                axes[1].plot([data['tailles_listes'][i] for i in indices], [data['Nb_Instructions_liste'][i] for i in indices], marker='x', linestyle='--', label=f"{algorithme}")

                #c'est pour forcer les graduations de l'axe x à utiliser les tailles de liste exactes
                axes[1].set_xticks([data['tailles_listes'][i] for i in indices])
                axes[1].set_xticklabels([str(data['tailles_listes'][i]) for i in indices])

        
        fig.suptitle(f'Performance des algorithmes pour un désordre de {pourcentage}%')
        axes[0].set_title('Temps pris par algorithme en fonction de la taille de la liste')
        axes[0].set_xlabel('Taille de la liste')
        axes[0].set_ylabel('Temps pris (seconds)')
        axes[0].legend()

        axes[1].set_title('Le Nombre d\'instructions par algorithme en fonction de la taille de la liste')
        axes[1].set_xlabel('Taille de la liste')
        axes[1].set_ylabel('NbInstructions')
        axes[1].legend()

        plt.show()
if __name__ == "__main__":
    fichier_csv = "stats.csv"
    
    donnees_algorithmes = lire_donnees_csv(fichier_csv)
    creer_figures_par_desordre(donnees_algorithmes)
