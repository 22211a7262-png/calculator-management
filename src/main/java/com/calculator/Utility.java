package com.calculator;

public class Utility {

    public void login() {

        // Hardcoded password (Security Hotspot)
        String password = "admin123";

        // Unused variable (Code Smell)
        int totalUsers = 150;

        System.out.println("Login Successful");

    }

    // Dead code (Unused private method)
    private void printWelcomeMessage() {

        System.out.println("Welcome to Calculator Management System");

    }

}