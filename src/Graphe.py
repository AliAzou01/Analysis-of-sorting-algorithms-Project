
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
            taille_liste = int(row[' Taille'])
            #print(f"La taille est de:{taille_liste}")
            temps_pris = float(row[' TempsPris'])
            nb_instuctions = int(row[' NbInstructions'])
            
            if algorithme not in algorithmes:
                algorithmes[algorithme] = {'tailles_listes': [], 'temps_pris_liste': [], "Nb_Instructions_liste":[]}
                
            algorithmes[algorithme]['tailles_listes'].append(taille_liste)
            algorithmes[algorithme]['temps_pris_liste'].append(temps_pris)
            algorithmes[algorithme]['Nb_Instructions_liste'].append(nb_instuctions)
    
    return algorithmes

# Fonction pour créer le graphe
def creer_graphe_temps(algorithmes):
    for algorithme, data in algorithmes.items():
        # Tracer la première série de données : Temps pris
        plt.plot(data['tailles_listes'], data['temps_pris_liste'], marker='o', linestyle='-', label=f"{algorithme} - Temps pris")

       
    plt.title('Temps pris par algorithme en fonction de la taille de la liste')
    plt.xlabel('Taille de la liste')
    plt.ylabel('Temps pris (seconds)')
    plt.legend()
    plt.show()
    

def creer_graphe_NbInstruction(algorithmes):
    for algorithme, data in algorithmes.items():
        # Tracer la deuxième série de données : Nombre d'instructions
        plt.plot(data['tailles_listes'], data['Nb_Instructions_liste'], marker='x', linestyle='--', label=f"{algorithme} - NbInstructions")

    plt.title('Le Nombre d\'instructions par algorithme en fonction de la taille de la liste')
    plt.xlabel('Taille de la liste')
    plt.ylabel('NbInstructions')
    plt.legend()
    plt.show()

# Exemple d'utilisation avec lecture des données depuis un fichier CSV
if __name__ == "__main__":
    fichier_csv = "Data.csv"

    # with open(fichier_csv, newline='') as csvfile:
    #     reader = csv.DictReader(csvfile)
    #     for row in reader:
    #         print(row[' taille'])
    #         print(row)
    # print("hello")
    donnees_algorithmes = lire_donnees_csv(fichier_csv)
    print ("hello")
    
    # Création du graphe
    creer_graphe_temps(donnees_algorithmes)
    creer_graphe_NbInstruction(donnees_algorithmes)


