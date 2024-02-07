#!/bin/bash

#javac -g Main.java Random_Generator.java Random_Generator_optimised.java SelectionSort.java SortingAlgorithms.java

if [ $? -eq 0 ]; then

    echo -n "Please insert the size of the array : "
    read tailleTableau

    echo -n "Please insert the disorder percentage : "
    read pourcentageDesordre

    # Ajouter l'en-tête uniquement si le fichier est vide ou n'existe pas
    if [ ! -s "stats.txt" ]; then
        echo -e "Algorithme\tTaille\tDesordrePourcentage\tTempsPris\tNbInstructions" > stats.txt
    fi

    java Main $tailleTableau $pourcentageDesordre >> stats.txt

    echo "Execution ended. Results available at stats.txt."
else
    echo "Compilation error!. Verify your code."
fi
