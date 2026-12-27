package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println(greet("Jenkins"));
    }

    public static String greet(String name) {
        if (name == null || name.isBlank()) {
            return "Bonjour, inconnu !";
        }
        return "Bonjour, " + name + " !";
    }

    public static int add(int a, int b) {
        return a + b;
    }
}