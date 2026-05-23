package com.example.app;

public class App {

    public static void main(String[] args) {

        System.out.println(
            greet("Chethan")
        );

    }

    public static String greet(String name){

        return "Hello " + name
        + " Welcome to upgraded Maven CI/CD project";

    }

}

