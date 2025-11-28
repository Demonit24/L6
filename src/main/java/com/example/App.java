package com.example;

public class App {
    public String getGreeting() {
        return "Hello Jenkins CI/CD!";
    }

    public int add(int a, int b) {
        return a + b;
    }
    public int add2(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(new App().getGreeting());
        System.out.println("2 + 3 = " + new App().add(2, 3));
    }
}