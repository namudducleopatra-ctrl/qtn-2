/*
 * VUPay Application - Victoria University Course Information System
 * Author: edengilbert
 */
package qn2.vupay;

import java.util.Scanner;

/**
 * Main class for VUPay Application
 * Victoria University Kampala, Uganda
 * Course Enrollment System for East Africa and Beyond
 * 
 * @author edengilbert
 */
public class QN2VUPay {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message and available courses
        System.out.println("========================================");
        System.out.println("    VICTORIA UNIVERSITY KAMPALA");
        System.out.println("         VUPay - Course System");
        System.out.println("========================================");
        System.out.println("\nAvailable Modules:");
        System.out.println("------------------------------------------");
        System.out.println("Code\tModule Name\t\t\tTuition");
        System.out.println("------------------------------------------");
        System.out.println("BSF\tBSc. Software Engineering\t900,000");
        System.out.println("BIT\tBSc. Information Technology\t750,000");
        System.out.println("BCS\tBSc. Computer Science\t\t800,000");
        System.out.println("BCE\tBSc. Computer Engineering\t950,000");
        System.out.println("------------------------------------------");
        
        // Prompt user to enter module code
        System.out.print("\nEnter Module Code: ");
        String moduleCode = scanner.nextLine();
        
        // Get and display course details using VUCourses class
        String courseDetails = VUCourses.getCourseDetails(moduleCode);
        System.out.println(courseDetails);
        
        // Close scanner
        scanner.close();
    }
}
