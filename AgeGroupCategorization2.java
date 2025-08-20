package Lec4_Conditional;

import java.util.Scanner;

public class AgeGroupCategorization2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = scanner.nextInt();
        if(age >= 0 && age <=12){
            System.out.println("Child");
        }else if(age <= 19){
            System.out.println("Teenager");
        }else if(age<=59){
            System.out.println("Adult");
        }else{
            System.out.println("Senior");
        }
    }
}
