#lanch.sh
#!/bin/bash

generator="$4"
build="$3"
tailleTableau="$1"
pourcentageDesordre="$2"

#vérifier si le nombre d'arguments passé est égale à 4
if [ $# -eq 4 ]; then

    
    java -cp $build model.Main $tailleTableau $pourcentageDesordre $generator
   
   
else
    echo "Error!. The expected number of arguments is not valid."
fi
