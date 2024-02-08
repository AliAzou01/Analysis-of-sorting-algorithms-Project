#!/bin/bash
javac -g -d ../../build *.java algorithms/*.java generators/*.java ../utils/*.java

main_script="launch.sh"
rm stats.txt
# Liste des tailles de tableau
taille_tableau_list=(3000 4000 5000 6000 7000 8000 9000 10000)

# Liste des pourcentages de désordre
pourcentage_desordre_list=(20 50 60 90)

# Boucle pour exécuter le script avec différentes tailles et pourcentages
for taille in "${taille_tableau_list[@]}"; do
    for pourcentage in "${pourcentage_desordre_list[@]}"; do
        echo "Running script with taille=$taille and pourcentage=$pourcentage"
        echo -e "$taille\n$pourcentage" | bash "$main_script"
    done
done

echo "Script complet."
