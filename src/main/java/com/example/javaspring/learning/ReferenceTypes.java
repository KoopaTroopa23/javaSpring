package com.example.javaspring.learning;

public class ReferenceTypes {

    //  FOCUS:  String, == vs .equals(), null, and wrapper types like Integer

    private int id;                   // Fields
    private String name;

    public ReferenceTypes(int id) {           // Constructors
        this.id = id;
    }

    public ReferenceTypes(String name) {
        this.name = name;
    }

    static void rename(ReferenceTypes r) {
        r.name = "Adeline";
    }


    public static void main(String[] args) {

        ReferenceTypes example = new ReferenceTypes(5);      // creating object           example (variable)  ReferenceType creates object
        ReferenceTypes example2 = new ReferenceTypes("Kevin");
        System.out.println(example.id);
        rename(example2);
        System.out.println(example2.name);
        Integer a = 128;           // Integer is an object it compares references not values
        Integer b = 128;           // makes 2 separate objects
        System.out.println(a == b);             // compares the objects
        System.out.println(a.equals(b));     


        


        // Reference Variables and Predefined Reference Types
        //  Reference Type     - any class that you create     class ReferenceType
        //  Reference Variable -                               variable  example


    }

}
