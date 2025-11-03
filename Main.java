package app;                                                  

import java.util.ArrayList;                                    // Import ArrayList for dynamic student storage
import java.util.Scanner;                                      // Import Scanner for console input
import java.io.BufferedReader;                                 // Import BufferedReader for reading files efficiently
import java.io.FileNotFoundException;                          // Import for handling missing files
import java.io.FileReader;                                     // Import for opening files for reading
import java.io.FileWriter;                                     // Import for opening files for writing
import java.io.IOException;                                    // Import for general I/O exceptions
import java.io.PrintWriter;                                    // Import PrintWriter for easy line writing


public class Main {                                            
    private static final String DATA_FILE = "students.txt";   
    private static final ArrayList<Student> students = new ArrayList<>(); 

    // Program entry point
    public static void main(String[] args) {                   
        Scanner input = new Scanner(System.in);                 
        while (true) {                                        
            printMenu();                                      
            System.out.print("Enter your choice: ");          
            String raw = input.nextLine();                   
            int choice;                                         
            try {                                              
                choice = Integer.parseInt(raw); 
                // if we use -> we do not need break 
                switch (choice) {                              
                    case 1 -> addStudent(input);               
                    case 2 -> viewStudents();                  
                    case 3 -> showStatistics();                
                    case 4 -> saveData();                       
                    case 5 -> loadData();                       
                    case 6 -> {                                
                        System.out.println("Exiting...");        
                        input.close();                          
                        return;                                
                    }
                    default -> System.out.println("Invalid choice. Try 1-6.");
                }
            } catch (NumberFormatException e) {                
                System.out.println(" Please enter a number (1-6)."); 
            }
        }
    }

    // Helper to print the main menu
    private static void printMenu() {                           
        System.out.println("\n=== Student Grade Tracker ===");  
        System.out.println("1. Add Student");                   
        System.out.println("2. View Students");                
        System.out.println("3. Show Statistics");               
        System.out.println("4. Save Data");                     
        System.out.println("5. Load Data");                     
        System.out.println("6. Exit");                          
    }

    // Add a student with validation and duplicate check
    private static void addStudent(Scanner input) {             
        try {                                                   
            System.out.print("Enter student name: ");          
            String name = input.nextLine().trim();              
            if (name.isEmpty()) {                               
                System.out.println("Name cannot be empty."); 
                return;                                         
            }

            System.out.print("Enter grade (0-100): ");          
            String graw = input.nextLine().trim();              
            double grade = Double.parseDouble(graw);            

            if (grade < 0 || grade > 100) {                    
                throw new IllegalArgumentException("Grade must be between 0 and 100."); 
            }

            Student candidate = new Student(name, grade);       

            if (students.contains(candidate)) {                 
                System.out.println(" Student already exists (same name).");
                return;                                        
            }

            students.add(candidate);                            
            System.out.println("✅ Student added.");            
        } catch (NumberFormatException e) {                    
            System.out.println(" Invalid grade. Please enter a number like 87 or 92.5."); 
        } catch (IllegalArgumentException e) {                  
            System.out.println("️ " + e.getMessage());         
        }
    }

    
    private static void viewStudents() {                       
        if (students.isEmpty()) {                               
            System.out.println("No students to show.");         
            return;                                            
        }
        System.out.println("\n-- Student List  ---");           
        for (Student s : students) {                            
            System.out.println(s);                              
        }
        System.out.printf("Total: %d student(s).%n", students.size()); 
    }

    // Compute average, top, and lowest grades
    private static void showStatistics() {                     
        if (students.isEmpty()) {                              
            System.out.println("No data for statistics.");      
            return;                                           
        }

        double sum = 0.0;                                       
        double max = -1.0;                                      
        double min = 101.0;                                     
        String top = "";                                       
        String low = "";                                       

        for (Student s : students) {                           
            double g = s.getGrade();                           
            sum += g;                                           
            if (g > max) { max = g; top = s.getName(); }        
            if (g < min) { min = g; low = s.getName(); }        
        }

        double avg = sum / students.size();                    
        System.out.printf("Average: %.2f%n", avg);              
        System.out.printf("Top: %s (%.2f)%n", top, max);        
        System.out.printf("Lowest: %s (%.2f)%n", low, min);     
    }

    
    private static void saveData() {                            
        try (PrintWriter out = new PrintWriter(new FileWriter(DATA_FILE))) { 
            for (Student s : students) {                      
                out.println(s.getName() + "," + s.getGrade()); 
            }
            System.out.println("Saved to " + DATA_FILE);      
        } catch (IOException e) {                               
            System.out.println(" Save failed: " + e.getMessage()); 
        }
    }

    
    private static void loadData() {                            
        try (BufferedReader br = new BufferedReader(new FileReader(DATA_FILE))) { 
            students.clear();                                   
            String line;                                        
            while ((line = br.readLine()) != null) {           
                String[] parts = line.split(",");             
                if (parts.length == 2) {                       
                    String name = parts[0].trim();             
                    double grade = Double.parseDouble(parts[1].trim()); 
                    students.add(new Student(name, grade));    
                }
            }
            System.out.println("Loaded from " + DATA_FILE);   
        } catch (FileNotFoundException e) {                     
            System.out.println(" No save file found. Try 'Save Data' first."); 
        } catch (IOException e) {                               
            System.out.println(" Load failed: " + e.getMessage()); 
        } catch (NumberFormatException e) {                     
            System.out.println("Corrupt data in file (invalid grade)."); 
        }
    }
}
