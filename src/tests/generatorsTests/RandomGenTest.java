package tests.generatorsTests;



import static org.junit.Assert.*;

import java.util.Arrays;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.JUnitCore;

import model.generators.*;

public class RandomGenTest {
    private boolean allTestsPassed;
    


    @Before
    public void setUp() {
        allTestsPassed =true;
    }
    

   

    @Test
    public void testIsAcceptablePercentage() {
        try {
            System.out.println("==========Test isAcceptable lancé:==========\n");
            RandomGenerator gen = new RandomGenerator(100, 50); // 50% disorder
            assertFalse(gen.isAcceptablePercentage()); 
            
            System.out.println("Test isAcceptable with porcentage of 47% lunched:\n");
            gen.setRealPercentage(47); 
            assertTrue(gen.isAcceptablePercentage()); 
            System.out.println("Test isAcceptable with porcentage of 47% passed:\n");

            System.out.println("Test isAcceptable with porcentage of 48% lunched:\n");
            gen.setRealPercentage(48); 
            assertTrue(gen.isAcceptablePercentage()); 
            System.out.println("Test isAcceptable with porcentage of 48% passed:\n");

            System.out.println("Test isAcceptable with porcentage of 46% lunched:\n");
            gen.setRealPercentage(46); 
            assertFalse(gen.isAcceptablePercentage()); 
            System.out.println("Test isAcceptable with porcentage of 46% passed:\n");

            System.out.println("Test isAcceptable with porcentage of 53% lunched:\n");
            gen.setRealPercentage(53); 
            assertTrue(gen.isAcceptablePercentage()); 
            System.out.println("Test isAcceptable with porcentage of 53% passed:\n");

            System.out.println("Test isAcceptable with porcentage of 54% lunched:\n");
            gen.setRealPercentage(54); 
            assertFalse(gen.isAcceptablePercentage()); 
            System.out.println("Test isAcceptable with porcentage of 54% passed:\n");

            System.err.println("Test isAcceptable Réussit\n");
        } catch (Exception e) {
            allTestsPassed = false;
            throw(e);
        }
    }

    @Test
    public void calculateRealPercentageTest(){

        try {
            System.out.println("==========Test calculatePercentage lunched:==========\n");
            
            System.out.println("Test with no difference ordred table lunched\n");
            RandomGenerator gen = new RandomGenerator(6, 0);
            //int[] originalTable = {1,2,3,4,5,6};
            int[] disorderedTable = {0,1,2,3,4,5};
            gen.calculateRealPercentage(disorderedTable);
            assertEquals(0, gen.getNb_differences());
            assertEquals(0.0, gen.getRealPercentage(),0.01);
            System.out.println("Test with no difference ordred table passed\n");


            RandomGenerator gen1 = new RandomGenerator(6, 100);
            System.out.println("Test with all disordered table lunched\n");
            int[] disorderedTable1 = {5,4,3,2,1,0};
            gen1.calculateRealPercentage(disorderedTable1);
            assertEquals(6, gen1.getNb_differences());
            assertEquals(100.0, gen1.getRealPercentage(),0.01);
            System.out.println("Test with all disordered  table passed\n");


            RandomGenerator gen2 = new RandomGenerator(8, 50);
            System.out.println("Test with partial disordered table lunched\n");
            int[] disorderedTable2 =  {0,1,2,4,3,5,7,6};
            gen2.calculateRealPercentage(disorderedTable2);
            assertEquals(4, gen2.getNb_differences());
            assertEquals(50.0, gen2.getRealPercentage(),0.01);
            System.out.println("Test with partial disordered  table passed\n");


            RandomGenerator gen3 = new RandomGenerator(6, 50);
            System.out.println("Test with empty table lunched\n");
            int[] disorderedTable3 = {};
            gen3.calculateRealPercentage(disorderedTable3);
            assertEquals(0, gen3.getNb_differences());
            assertEquals(0.0, gen3.getRealPercentage(),0.01);
            System.out.println("Test with empty  table passed\n");
        } catch (Exception e) {
            allTestsPassed = false;
            throw(e);
        }
        

    }

    @Test
    public void testGenerate() {
        try {
            System.out.println("==========Test de la methode generate lancé:==========\n");
            System.out.println("Test generate with half disorder porcentage lunched:\n");
            RandomGenerator gen = new RandomGenerator(100, 50); 
            int[] res = gen.generate();
            //System.out.println(Arrays.toString(res));
            
            // vérifier que la taille du tableau est correte
            assertEquals(100, res.length);
            assertEquals(true,gen.isAcceptablePercentage());
            System.out.println("Test generate with half disorder porcentage passed:\n");


            System.out.println("Test generate with 0 disorder porcentage lunched:\n");
            RandomGenerator gen1 = new RandomGenerator(100, 0); 
            int[] res1 = gen1.generate();
            
            
            // vérifier que la taille du tableau est correte
            assertEquals(100, res1.length);
            assertTrue(sameArray(gen1.getTab(), res1));
            assertEquals(true,gen1.isAcceptablePercentage());
            System.out.println("Test generate with 0 disorder porcentage passed:\n");
            

            System.out.println("Test generate with Max disorder porcentage lunched:\n");
            RandomGenerator gen2 = new RandomGenerator(100, 100); 
            int[] res2 = gen2.generate();
            
            // vérifier que la taille du tableau est correte
            assertEquals(100, res2.length);
            assertEquals(true, gen2.isAcceptablePercentage());
            System.out.println("Test generate with Max disorder porcentage passed:\n");


           
            

            System.out.println("Test de la methode generate Réussi\n");
        } catch (Exception e) {
            allTestsPassed = false;
            throw(e);
        }





         
    }
    public boolean sameArray(int[] tab1,int[] tab2){
        if(tab1.length!=tab2.length)
            return false;
        for (int i = 0; i < tab2.length; i++) {
            if(tab1[i]!=tab2[i])
                return false;
        }

        return true;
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
