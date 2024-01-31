#!/bin/bash


javac -d ./build Main.java Random_Generator.java Random_Generator_optimised.java SelectionSort.java SortingAlgorithms.java


if [ $? -eq 0 ]; then
    
    echo -n "Please insert the size of the array : "
    read tailleTableau

    
    echo -n "Please insert the disorder percentage : "
    read pourcentageDesordre

    
    java -cp "./build" Main $tailleTableau $pourcentageDesordre >> stats.txt

    
    echo "Execution ended. Results available at stats.txt."
else
    
    echo "Compilation error!. Verify your code."
fi

