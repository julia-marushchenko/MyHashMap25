/**
 *  Java program to store key-pairs in a collection.
 */

package com.mycollections;

import java.util.HashMap;
import java.util.Map;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Map<Integer, Double> numbers = new HashMap<>();

        // Add.
        numbers.put(2, 8.0);
        numbers.put(1, 9.7);
        numbers.put(3, 7.5);
        numbers.put(4, 7.8);
        numbers.put(0, 6.4);
        numbers.put(5, 2.1);

        // Display.
        System.out.println(numbers); // Output: {0=6.4, 1=9.7, 2=8.0, 3=7.5, 4=7.8, 5=2.1}

        // Update.
        numbers.replace(3, 7.7);

        // Display.
        System.out.println(numbers); // Output: {0=6.4, 1=9.7, 2=8.0, 3=7.7, 4=7.8, 5=2.1}

        // Clear.
        numbers.clear();

    }
}