

package JavaAssignment;

import java.util.Scanner;

// Enum defining grades with min and max marks
enum Grade {
    DISTINCTION(80, 100),
    FIRST(65, 79),
    SECOND(50, 64),
    PASS(40, 49),
    FAIL(0, 39);

    private final int min;
    private final int max;

    // Constructor for Enum
    Grade(int min, int max) {
        this.min = min;
        this.max = max;
    }

    public int getMin() { return min; }
    public int getMax() { return max; }
}

public class GradeEnumDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Available Grades: DISTINCTION, FIRST, SECOND, PASS, FAIL");
        System.out.print("Enter your grade: ");
        String input = sc.next().toUpperCase();

        try {
            // Recognize and convert string input to Enum object
            Grade selectedGrade = Grade.valueOf(input);
            
            System.out.println("Grade Details for " + selectedGrade + ":");
            System.out.println("Minimum Marks: " + selectedGrade.getMin());
            System.out.println("Maximum Marks: " + selectedGrade.getMax());
            
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Grade entered! Please use the names listed above.");
        } finally {
            sc.close();
        }
    }
}
