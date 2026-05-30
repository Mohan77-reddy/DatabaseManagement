import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

// Class representing a Student record
class Student {
    String rollNumber;
    String name;
    double gpa;

    public Student(String rollNumber, String name, double gpa) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.gpa = gpa;
    }
}

public class Main {
    public static void main(String[] args) {
        // BufferedReader and StringTokenizer provide fast I/O performance on CodeChef
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokenizer = null;

        // Student Records database: Roll Number -> Student Object
        Map<String, Student> database = new HashMap<>();

        System.out.println("=== CodeChef Student Database System ===");
        boolean running = true;

        while (running) {
            System.out.println("\nSelect Operation:");
            System.out.println("1. Add / Update Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Display All Records");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");

            try {
                String line = reader.readLine();
                if (line == null) break;
                tokenizer = new StringTokenizer(line);
                
                if (!tokenizer.hasMoreTokens()) continue;
                int choice = Integer.parseInt(tokenizer.nextToken());

                switch (choice) {
                    case 1:
                        // Add or Update Student Record
                        System.out.println("\nEnter Details (Format: RollNumber Name GPA):");
                        System.out.print("Input: ");
                        String detailsLine = reader.readLine();
                        if (detailsLine == null) break;
                        
                        tokenizer = new StringTokenizer(detailsLine);
                        if (tokenizer.countTokens() < 3) {
                            System.out.println("Error: Missing parameters. Provide Roll Number, Name, and GPA.");
                            break;
                        }
                        
                        String rollNum = tokenizer.nextToken().trim();
                        String name = tokenizer.nextToken().trim();
                        double gpa = Double.parseDouble(tokenizer.nextToken());

                        // Input Validation for standard GPA boundaries
                        if (gpa < 0.0 || gpa > 4.0) {
                            System.out.println("Error: GPA must be between 0.0 and 4.0.");
                            break;
                        }

                        if (database.containsKey(rollNum)) {
                            Student existing = database.get(rollNum);
                            existing.name = name;
                            existing.gpa = gpa;
                            System.out.println("Student Roll Number " + rollNum + " updated successfully!");
                        } else {
                            database.put(rollNum, new Student(rollNum, name, gpa));
                            System.out.println("Student record added successfully!");
                        }
                        break;

                    case 2:
                        // Remove Student Record
                        System.out.print("\nEnter Roll Number to remove: ");
                        String removeRoll = reader.readLine().trim();
                        
                        if (database.containsKey(removeRoll)) {
                            database.remove(removeRoll);
                            System.out.println("Record removed successfully.");
                        } else {
                            System.out.println("Error: Student Roll Number not found.");
                        }
                        break;

                    case 3:
                        // Search Student Record
                        System.out.print("\nEnter Roll Number to search: ");
                        String searchRoll = reader.readLine().trim();
                        
                        if (database.containsKey(searchRoll)) {
                            Student s = database.get(searchRoll);
                            System.out.println("\n--- Record Found ---");
                            System.out.println("Roll Number: " + s.rollNumber);
                            System.out.println("Student Name: " + s.name);
                            System.out.println("GPA         : " + s.gpa);
                        } else {
                            System.out.println("Error: Student Roll Number not found.");
                        }
                        break;

                    case 4:
                        // Display All Records
                        System.out.println("\n--- Current Student Records ---");
                        if (database.isEmpty()) {
                            System.out.println("The database is currently empty.");
                        } else {
                            System.out.printf("%-15s %-25s %-10s\n", "Roll Number", "Name", "GPA");
                            System.out.println("--------------------------------------------------");
                            for (Student s : database.values()) {
                                System.out.printf("%-15s %-25s %-10.2f\n", s.rollNumber, s.name, s.gpa);
                            }
                            System.out.println("--------------------------------------------------");
                            System.out.println("Total Students Enrolled: " + database.size());
                        }
                        break;

                    case 5:
                        // Exit
                        running = false;
                        System.out.println("Exiting System. Database closed.");
                        break;

                    default:
                        System.out.println("Invalid execution token. Please pick an option from 1 to 5.");
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Input parsing error. Check data structure and formats.");
            }
        }
    }
}