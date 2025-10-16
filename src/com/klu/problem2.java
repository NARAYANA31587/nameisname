package com.klu;

import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {
    	Scanner check = new Scanner(System.in); 

        System.out.print("Enter a character: "); 
        char ch = check.next().charAt(0); 

        
        boolean isAlphabet = Character.isLetter(ch);
        boolean isNumber = Character.isDigit(ch);

        System.out.println("Is an Alphabet : " + isAlphabet);
        System.out.println("Is a Number : " + isNumber);



}
}
