package tests.generatorsTests;


import static org.junit.Assert.*;

import java.util.Arrays;

import org.junit.*;
import org.junit.runner.JUnitCore;
import model.generators.*;

public class MissPlacedValueGenTests {

    private boolean allTestsPassed;
    


    @Before
    public void setUp() {
        allTestsPassed =true;
    }
    

    @Test
    public void testGenerate() {
        try {
            System.out.println("==========Test de la methode generate lancé:==========\n");
            System.out.println("Test generate launched pour un tableau de taille 100\n");
            MisplacedValueGenerator gen = new MisplacedValueGenerator(100); 
            int[] res = gen.generate();

            // vérifier que la taille du tableau est correte
            assertEquals(100, res.length);
            assertEquals(1, nbMissplacedValues(res));
            System.out.println("Test generate pour un tableau de taille 100 passed:\n");









            System.out.println("Test de la methode generate Réussi\n");
        } catch (Exception e) {
            allTestsPassed = false;
            throw(e);
        }


        
        
    }
    
    public int nbMissplacedValues(int[] tab){
        int cpt=0;
        for (int i = 0; i < tab.length-1; i++) {
            if(tab[i]>tab[i+1]){
                cpt++;
            }
        }
        return cpt;
    }


    @After
    public void tearDown(){
        if(allTestsPassed){
            System.out.println("all tests passed successfuly!********\n");
        }else{
            System.out.println("At least one test KO!*******\n");
        }
    }

    public static void main(String[] args) {
        // Exécuter les tests avec JUnit
        JUnitCore.runClasses(MissPlacedValueGenTests.class);
    }
}
