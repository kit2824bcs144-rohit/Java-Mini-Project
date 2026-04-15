package com.court;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Court Case Management ---");
            System.out.println("1. Add Case");
            System.out.println("2. View Cases");
            System.out.println("3. Update Case");
            System.out.println("4. Delete Case");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    AddCase.add();
                    break;
                case 2:
                    ViewCases.view();
                    break;
                case 3:
                    UpdateCase.update();
                    break;
                case 4:
                    DeleteCase.delete();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}