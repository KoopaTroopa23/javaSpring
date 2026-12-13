package com.example.javaspring.learning;

public class WrapperClasses {

    public static void main(String[] args) {

        // A wrapper class lets a plain value (like 5) act as an object. That gives it 3 things a plain value can't do: list, be null or user helper methods

        int number = 5;          // int = a plain number (primitive)

        Integer boxed = number;  // Integer = the same number inside an object (wrapper)

        System.out.println(boxed); // prints 5
    }
}
