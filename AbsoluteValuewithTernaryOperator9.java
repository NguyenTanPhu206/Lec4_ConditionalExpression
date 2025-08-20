package Lec4_Conditional;

import java.util.Scanner;

public class AbsoluteValuewithTernaryOperator9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int abs = (num >= 0) ? num : -num;
        System.out.println("The absolute value is " + abs);
    }
}
