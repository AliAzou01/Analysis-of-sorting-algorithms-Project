package tests.generatorsTests;


import static org.junit.Assert.*;

import java.util.Arrays;

import org.junit.*;
import org.junit.runner.JUnitCore;
import model.generators.*;

public class ReversedGenTest {

    private boolean allTestsPassed;
    


    @Before
    public void setUp() {
        allTestsPassed =true;
    }
    

    @Test
    public void testGenerate() {
        try {
            System.out.println("==========Test de la methode generate lancé:==========\n");
            System.out.println("Test generate with half disorder porcentage lunched:\n");
            ReversedGenerator gen = new ReversedGenerator(100); 
            int[] res = gen.generate();
            //System.out.println(Arrays.toString(res));
            
            // vérifier que la taille du tableau est correte
            assertEquals(100, res.length);
            System.out.println("Test generate with half disorder porcentage passed:\n");


            System.out.println("Test generate with 0 disorder porcentage lunched:\n");
            ReversedGenerator gen1 = new ReversedGenerator(100); 
            int[] res1 = gen1.generate();
            
            
            // vérifier que la taille du tableau est correte
            assertEquals(100, res1.length);

            System.out.println("Test generate with 0 disorder porcentage passed:\n");
            

            System.out.println("Test generate with Max disorder porcentage lunched:\n");
            ReversedGenerator gen2 = new ReversedGenerator(100); 
            int[] res2 = gen2.generate();
            
            // vérifier que la taille du tableau est correte
            assertEquals(100, res2.length);

            System.out.println("Test generate with Max disorder porcentage passed:\n");


           
            

            System.out.println("Test de la methode generate Réussi\n");
        } catch (Exception e) {
            allTestsPassed = false;
            throw(e);
        }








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
        JUnitCore.runClasses(RandomGenTest.class);
    }
}
