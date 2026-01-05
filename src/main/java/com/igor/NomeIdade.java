package com.igor;
import java.util.Scanner;

public class NomeIdade{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter your city: ");
        String city = sc.nextLine();



        System.out.println("You are " + name + ", " + age + " years old, and you live in " + city +  ".");

        sc.close();
    }
}