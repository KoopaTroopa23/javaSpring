package com.example.javaspring.learning;   // package = folder/namespace this class lives in

public class WhileNumberPlayer {            // public = anyone can use it | class = blueprint | WhileNumberPlayer = name YOU created

    //  FOCUS:  fields, constructors, methods (while loops are rare)

    private int limit;                      // private = only this class can touch it | int = whole number | limit = name YOU created

    public WhileNumberPlayer(int limit) {   // constructor: same name as class, runs on "new" | int limit = the value passed in
        this.limit = limit;                 // this = this object | = copies the passed-in value into the field
    }

    public void printSquaresUptoLimit() {   // void = returns nothing | printSquaresUptoLimit = method name YOU created
        int i = 1;                          // int = whole number | i = counter, starts at 1
        while (i <= limit) {                // while = repeat as long as the condition is true | <= means less than or equal
            System.out.println(i * i);      // System.out.println = BUILT INTO JAVA: prints a line | i * i = the square
            i++;                            // ++ = BUILT INTO JAVA: add 1 (without this the loop never ends)
        }
    }
}
