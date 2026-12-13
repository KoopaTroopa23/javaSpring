package com.example.javaspring.learning;

public class Loops {

    //  FOCUS:  IF and FOR LOOPs

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {        // start i at 0; keep going while i < 10 (0 to 9); add 1 each pass
            System.out.print(i + " ");              //   Use for when you know how many times to repeat, 
        }

        int j = 3;
        if (j > 2) {                            //    Use if to run code once, only when a condition is true.
            System.out.println("i is greater than 2");
        }


        int k = 7;
        while (k < 10) {                          // while when you repeat until something changes.
            System.out.println(k);
            k++;
        }

        int p = 0;                                // counter for the do-while
        do {                                      // do-while runs the body first, then checks the condition
            System.out.print(p + " ");
            p++;                                  
        } while (p < 5);                          
        System.out.println();


        WhileNumberPlayer player = new WhileNumberPlayer(10);   // WhileNumberPlayer = the class created | player = variable name | new = makes the object | (10) = limit
        player.printSquaresUptoLimit();                         // player. = use that object | printSquaresUptoLimit() = the method he created
        



    }

}
