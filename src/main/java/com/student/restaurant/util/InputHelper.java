package com.student.restaurant.util;

import com.student.restaurant.model.PaymentMethod;

import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner;

    public InputHelper() {
        scanner = new Scanner(System.in);
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    public int readPositiveInt(String prompt) {
        while (true) {
            int number = readInt(prompt);
            if (number > 0) {
                return number;
            }
            System.out.println("Number must be greater than 0.");
        }
    }

    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    public double readPositiveDouble(String prompt) {
        while (true) {
            double number = readDouble(prompt);
            if (number > 0) {
                return number;
            }
            System.out.println("Number must be greater than 0.");
        }
    }

    public String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (yes/no): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("yes") || input.equals("y")) {
                return true;
            }
            if (input.equals("no") || input.equals("n")) {
                return false;
            }
            System.out.println("Please enter yes or no.");
        }
    }

    public PaymentMethod readPaymentMethod(String prompt) {
        while (true) {
            System.out.print(prompt + " (CASH/CARD): ");
            String input = scanner.nextLine().trim().toUpperCase();
            try {
                return PaymentMethod.valueOf(input);
            } catch (IllegalArgumentException exception) {
                System.out.println("Please enter CASH or CARD.");
            }
        }
    }
}
