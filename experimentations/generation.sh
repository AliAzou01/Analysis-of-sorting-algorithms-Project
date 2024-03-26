#!/bin/bash

build="build"
launch_script="$(dirname "$0")/launch.sh"

# Liste des tailles de tableau
# Paramètres pour la progression arithmétique
taille_initiale=100
pas=100
nombre_etapes=4

# Liste des tailles de tableau
taille_tableau_list=()
for (( i=0; i<$nombre_etapes; i++ )); do
    taille=$((taille_initiale + i * pas))
    taille_tableau_list+=("$taille")
done

# Liste des pourcentages de désordre
pourcentage_desordre_list=(20 50 60 90)

# Initialisation de la taille du fichier
file_size=0
# Initialisation du compteur pour le nom du fichier
file_count=1
# Création du premier fichier
stats_file="$(dirname "$0")/stats/stats_$file_count.txt"
echo -e "Algorithme\tTaille\tDesordrePourcentage\tTempsPris\tNbInstructions" > "$stats_file"
# Boucle pour exécuter le script avec différentes tailles et pourcentages


        # Début du comptage du temps
        start_time=$(date +%s)


for taille in "${taille_tableau_list[@]}"; do
    for pourcentage in "${pourcentage_desordre_list[@]}"; do
        echo "[Main] Running script with size=$taille and disorder pourcentage=$pourcentage"



        # Exécuter le script de lancement
        bash "$launch_script" "$taille" "$pourcentage" "$build" >> "$stats_file"


        
        # Vérifier la taille du fichier après chaque exécution
        file_size=$(stat -c%s "$stats_file")
        
        # Si la taille du fichier dépasse 50 ko, créer un nouveau fichier
        if [ $file_size -gt 5000 ]; then
            ((file_count++))

            stats_file="$(dirname "$0")/stats_$file_count.txt"
            echo -e "Algorithme\tTaille\tDesordrePourcentage\tTempsPris\tNbInstructions" > "$stats_file"
            echo -e "\n[File] New file created: $stats_file\n"
        fi
    done
done

                  # Fin du comptage du temps
        end_time=$(date +%s)
        # Calcul du temps pris
        elapsed_time=$((end_time - start_time))
        
        # Affichage du temps pris
        echo "Time taken : $elapsed_time seconds"
        

echo "Script complet."
