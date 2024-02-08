#!/bin/bash


if [ $? -eq 0 ]; then


    read tailleTableau


    read pourcentageDesordre

    # Ajouter l'en-tête uniquement si le fichier est vide ou n'existe pas
    if [ ! -s "stats.txt" ]; then
        echo -e "Algorithme\tTaille\tDesordrePourcentage\tTempsPris\tNbInstructions" > stats.txt
    fi

    java -cp "../../build" Main $tailleTableau $pourcentageDesordre >> stats.txt

    echo "Execution ended. Results available at stats.txt."
else
    echo "Compilation error!. Verify your code."
fi
