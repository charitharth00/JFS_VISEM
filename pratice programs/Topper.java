import java.util.*;
public class Topper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        String[] names = new String[n];
        int[] totalMarks = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = sc.next();
            int sum = 0;
            System.out.println("Enter marks of 5 subjects:");
            for (int j = 0; j < 5; j++) {
                sum += sc.nextInt();
            }
            totalMarks[i] = sum;
        }
        int maxTotal = totalMarks[0];
        for (int i = 1; i < n; i++) {
            if (totalMarks[i] > maxTotal) {
                maxTotal = totalMarks[i];
            }
        }

        // Print all toppers
        System.out.println("\nTopper(s):");
        for (int i = 0; i < n; i++) {
            if (totalMarks[i] == maxTotal) {
                System.out.println(names[i] + " with total marks: " + maxTotal);
            }
        }
    }
}
