#!/bin/bash
javac -g -d ../../build *.java algorithms/*.java generators/*.java ../utils/*.java

fichier="launch.sh"
rm stats.txt
# Liste des tailles de tableau
taille_tableau_list=(10000 12000 15000 20000 30000 40000)

# Liste des pourcentages de désordre
pourcentage_desordre_list=(20 50 60 90)

# Boucle pour exécuter le script avec différentes tailles et pourcentages
for taille in "${taille_tableau_list[@]}"; do
    for pourcentage in "${pourcentage_desordre_list[@]}"; do
        echo "Running script with taille=$taille and pourcentage=$pourcentage"
        echo -e "$taille\n$pourcentage" | bash "$fichier"
    done
done

echo "Script complet."
