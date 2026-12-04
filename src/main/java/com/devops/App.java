package com.devops;

public class App {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println("DevOps Lab Maven Build Successful!");
        System.out.println("10 + 5 = " + app.add(10, 5));
    }
}
