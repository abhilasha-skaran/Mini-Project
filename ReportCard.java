
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int[] marks = new int[5];
    int total = 0;
    double percentage;
    String grade;

    void inputData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();

        System.out.println("Enter marks for 5 subjects:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }
    }

    void calculateResults() {
        percentage = total / 5.0;

        if (percentage >= 90) grade = "A+";
        else if (percentage >= 80) grade = "A";
        else if (percentage >= 70) grade = "B";
        else if (percentage >= 60) grade = "C";
        else if (percentage >= 50) grade = "D";
        else grade = "F";
    }

    void displayReportCard() {
        System.out.println("\n--- Student Report Card ---");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
    }
}

public class ReportCard {
    public static void main(String[] args) {
        Student s = new Student();
        s.inputData();
        s.calculateResults();
        s.displayReportCard();
    }
}