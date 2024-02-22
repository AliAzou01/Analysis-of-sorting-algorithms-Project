#!/bin/bash

build="$1"
#dirname $0 c'est le chemin coomplet vers le script qu'on est entrain d'executer
launch_script="$(dirname "$0")/launch.sh"

# Liste des tailles de tableau
taille_tableau_list=(10000 12000 15000 17000 20000 25000 30000)

# Liste des pourcentages de désordre
pourcentage_desordre_list=(20 50 60 90)

# Boucle pour exécuter le script avec différentes tailles et pourcentages
for taille in "${taille_tableau_list[@]}"; do
    for pourcentage in "${pourcentage_desordre_list[@]}"; do
        echo "Running script with taille=$taille and pourcentage=$pourcentage"
        
        bash "$launch_script" "$taille" "$pourcentage" "$build"
    done
done

echo "Script complet."
