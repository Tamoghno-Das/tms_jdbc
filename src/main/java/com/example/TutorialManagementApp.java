package com.example;

import com.example.dao.TutorialDAO;
import com.example.dao.impl.TutorialDAOImpl;
import com.example.exception.DatabaseOperationException;
import com.example.exception.TutorialNotFoundException;
import com.example.model.Tutorial;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class TutorialManagementApp {

    static void main() {
        TutorialDAO tutorialDAO = new TutorialDAOImpl();
        Scanner sc = new Scanner(System.in);

        try {
            while (true) {
                System.out.println("\n===== Tutorial Management System =====");
                System.out.println("1. Add Tutorial");
                System.out.println("2. View Tutorial by ID");
                System.out.println("3. Update Tutorial");
                System.out.println("4. Delete Tutorial");
                System.out.println("5. Display All Tutorials");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> {

                        System.out.println("Enter Tutorial ID");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter URL: ");
                        String url = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Published Date (YYYY-MM-DD, leave blank if unknown): ");
                        String dateStr = sc.nextLine();
                        LocalDate publishedDate = null;
                        if (!dateStr.trim().isEmpty()) {
                            try {
                                publishedDate = LocalDate.parse(dateStr);
                            } catch (DateTimeParseException e) {
                                System.err.println("Invalid date format. Date will be set to null.");
                            }
                        }

                        tutorialDAO.add(new Tutorial(id,title, author, url, publishedDate));
                        System.out.println("Tutorial added successfully!");
                    }

                    case 2 -> {
                        System.out.print("Enter Tutorial ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        Tutorial t = tutorialDAO.getTutorialById(id);
                        System.out.println(t);
                    }

                    case 3 -> {
                        System.out.print("Enter Tutorial ID to update: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Title: ");
                        String newTitle = sc.nextLine();

                        System.out.print("Enter New Author: ");
                        String newAuthor = sc.nextLine();

                        System.out.print("Enter New URL: ");
                        String newUrl = sc.nextLine();

                        System.out.print("Enter New Published Date (YYYY-MM-DD): ");
                        String newDateStr = sc.nextLine();
                        LocalDate newDate = null;
                        try {
                            if (!newDateStr.trim().isEmpty())
                                newDate = LocalDate.parse(newDateStr);
                        } catch (DateTimeParseException e) {
                            System.err.println("Invalid date format, keeping date as null.");
                        }

                        tutorialDAO.updateTutorial(new Tutorial(id, newTitle, newAuthor, newUrl, newDate));
                    }

                    case 4 -> {
                        System.out.print("Enter Tutorial ID to delete: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        tutorialDAO.deleteTutorial(id);
                    }

                    case 5 -> {
                        List<Tutorial> tutorials = tutorialDAO.getAllTutorials();
                        if (tutorials.isEmpty()) {
                            System.out.println("No tutorials found.");
                        } else {
                            System.out.println("\n--- All Tutorials ---");
                            tutorials.forEach(System.out::println);
                        }
                    }

                    case 6 -> {
                        System.out.println("Exiting... Goodbye!");
                        sc.close();
                        return;
                    }

                    default -> System.out.println("Invalid choice! Please enter a number between 1–6.");
                }
            }
        } catch (DatabaseOperationException | TutorialNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}
