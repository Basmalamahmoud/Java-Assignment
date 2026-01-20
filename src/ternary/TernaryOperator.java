package ternary;

import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter num1: ");
        int num1 = input.nextInt();

        System.out.print("Enter num2: ");
        int num2 = input.nextInt();

        String greater =
                (num1 > num2) ? "num1 is greater" :
                        (num2 > num1) ? "num2 is greater" :
                                "Both are equal";

        System.out.println(greater);

        String evenOdd = (num1 % 2 == 0) ? "num1 is even" : "num1 is odd";
        System.out.println(evenOdd);
    }
}