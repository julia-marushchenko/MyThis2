/**
 * Java program to use this keyword for calling method and return instance of a class.
 */

package com.methods;

/**
 * Main class.
 */
public class Main {

    // Method get() to call method show and return instance of current class
    public Main get() {

        return this.show();

    }

    // Method show that return instance of a current class
    public Main show () {

        return this;

    }

    // ToString() method to write about class
    @Override
    public String toString() {
        return "Main class is created.";
    }

    // Main method to run java program
    public static void main(String[] args) {

        // Calling method get to create instance of a class Main{}.
        Main m = new Main();

        // Printing information about m instance
        System.out.println(m.get().toString());
    }
}