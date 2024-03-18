#!/bin/bash

build="$3"
tailleTableau="$1"
pourcentageDesordre="$2"
stats_file="$(dirname "$0")/stats.txt"

#vérifier si le nombre d'arguments passé est égale à 3
if [ $# -eq 3 ]; then

    # Ajouter l'en-tête uniquement si le fichier est vide ou n'existe pas
    if [ ! -f "$stats_file" ]; then
        echo -e "Algorithme\tTaille\tDesordrePourcentage\tTempsPris\tNbInstructions" > "$stats_file"
    fi
    
    java -cp $build model.Main $tailleTableau $pourcentageDesordre >> "$stats_file"

    echo "Execution ended. Results available at stats.txt."
else
    echo "Error!. The expected number of arguments is not valid."
fi
