package tests.algorithmsTests;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import model.algorithms.*;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.JUnitCore;

public class AlgorithmsTest {
    private boolean allTestsPassed;

    @Before
    public void setUp() {
        allTestsPassed = true;
    }

    @Test
    public void testAlgorithmes() {
        Set<Algorithm> algorithmsSet = new HashSet<>();

        Algorithm bubbleSort = new BubbleSort();
        Algorithm insertionSort = new InsertionSort();
        Algorithm mergeSort = new MergeSort();
        Algorithm selectionSort = new SelectionSort();
        Algorithm shellSort = new ShellSort();

        algorithmsSet.add(bubbleSort);
        algorithmsSet.add(insertionSort);
        algorithmsSet.add(mergeSort);
        algorithmsSet.add(selectionSort);
        algorithmsSet.add(shellSort);

        for (Algorithm algorithm : algorithmsSet) {
            System.out.println("Test " + algorithm.getName() + " launched");
            testSort(algorithm);
            System.out.println("Test " + algorithm.getName() + " Passed\n\n");
        }
    }

    public void testSort(Algorithm algorithm) {
        try {
            System.out.println("  Test sorting an empty array launched");
            int[] emptyArray = new int[0];
            algorithm.sort(emptyArray);
            assertTrue(emptyArray.length == 0 && algorithm.sort(emptyArray).length == 0);
            System.out.println("  Test sorting an empty array Passed \n");

            System.out.println("  Test sorting a small sorted array launched");
            int[] smallSortedArray = { 1, 2, 3 };
            assertTrue(verifyOrder(smallSortedArray, algorithm.sort(smallSortedArray)));
            System.out.println("  Test sorting a small sorted array passed\n");

            System.out.println("  Test sorting a large sorted array launched");
            int[] largeSortedArray = new int[1000];
            for (int i = 0; i < largeSortedArray.length; i++) {
                largeSortedArray[i] = i;
            }
            assertTrue(verifyOrder(largeSortedArray, algorithm.sort(largeSortedArray)));
            System.out.println("  Test sorting a large sorted array passed\n");

            System.out.println("  Test sorting a small array with duplicate values launched");
            int[] smallArrayWithDuplicates = { 2, 3, 1, 2 };
            assertTrue(verifyOrder(smallArrayWithDuplicates, algorithm.sort(smallArrayWithDuplicates)));
            System.out.println("  Test sorting a small array with duplicate values passed\n");

            System.out.println("  Test sorting a large array with duplicate values launched");
            int[] largeArrayWithDuplicates = new int[1300];
            for (int i = 0; i < largeArrayWithDuplicates.length; i++) {
                largeArrayWithDuplicates[i] = i % 53;
            }
            assertTrue(verifyOrder(largeArrayWithDuplicates, algorithm.sort(largeArrayWithDuplicates)));
            System.out.println("  Test sorting a large array with duplicate values Passed\n");

            System.out.println("  Test sorting a small unsorted array lunchde");
            int[] smallUnsortedArray = { 5, 3, 2, 4, 1 };
            assertTrue(verifyOrder(smallUnsortedArray, algorithm.sort(smallUnsortedArray)));
            System.out.println("  Test sorting a small unsorted array Passed\n");

            System.out.println("  Test sorting a large unsorted array launched");
            int[] largeUnsortedArray = new int[1400];
            for (int i = 0; i < largeUnsortedArray.length; i++) {
                largeUnsortedArray[i] = largeUnsortedArray.length - i;
            }
            assertTrue(verifyOrder(largeUnsortedArray, algorithm.sort(largeUnsortedArray)));
            System.out.println("  Test sorting a large unsorted array passed\n");

            System.out.println("  Test sorting a small array with same values launched");
            int[] smallArraySameValues = { 1, 1, 1, 1, 1 };
            assertTrue(verifyOrder(smallArraySameValues, algorithm.sort(smallArraySameValues)));
            System.out.println("  Test sorting a small array with same values passed \n" + //
                    "");

            System.out.println("  Test sorting a large array with same values launched");
            int[] largeArraySameValues = new int[1234];
            for (int i = 0; i < largeArraySameValues.length; i++) {
                largeArraySameValues[i] = 13;
            }
            assertTrue(verifyOrder(largeArraySameValues, algorithm.sort(largeArraySameValues)));
            System.out.println("  Test sorting a large array with same values Passed \n");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }
    }

    public boolean verifyOrder(int[] originalArray, int[] orderedArray) {
        if (originalArray.length != orderedArray.length) {
            System.out.println("Problem of Arrays length ");
            return false;
        }

        ArrayList<Integer> visited = new ArrayList<>();
        int countInOriginalArray;
        int countInOrderedArray;
        int elementToEvaluate;

        for (int i = 0; i < orderedArray.length; i++) {
            if (i != 0) {
                if ((orderedArray[i] < orderedArray[i - 1])) {
                    System.out.println("Sort Problem ");
                    return false;
                }
            }
            countInOriginalArray = 0;
            countInOrderedArray = 0;
            elementToEvaluate = orderedArray[i];
            if (!visited.contains(elementToEvaluate)) {
                for (int j = 0; j < orderedArray.length; j++) {
                    if (orderedArray[j] == elementToEvaluate) {
                        countInOrderedArray++;
                    }
                    if (originalArray[j] == elementToEvaluate) {
                        countInOriginalArray++;
                    }
                }
                visited.add(elementToEvaluate);
            }
            if (countInOrderedArray != countInOriginalArray) {
                System.out.println("Different values between OrderedArray and OriginalArray ");
                return false;
            }
        }
        return true;
    }

    @After
    public void tearDown() {
        if (allTestsPassed) {
            System.out.println("All tests of ALgorithems passed successfully!\n");
        } else {
            System.out.println("At least one test failed in ALgorithems tests!!\n");
        }
    }

    public static void main(String[] args) {
        // Exécuter les tests avec JUnit
        JUnitCore.runClasses(AlgorithmsTest.class);
    }

}
