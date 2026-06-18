import java.util.Scanner;

public class StudentResultManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[3];
        int[] marks = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter Student Name: ");
            names[i] = sc.next();

            System.out.print("Enter Marks: ");
            marks[i] = sc.nextInt();
        }

        System.out.println("\nStudent Results");

        for (int i = 0; i < 3; i++) {
            System.out.println("Name: " + names[i]);
            System.out.println("Marks: " + marks[i]);

            if (marks[i] >= 35) {
                System.out.println("Result: Pass");
            } else {
                System.out.println("Result: Fail");
            }

            System.out.println("----------------");
        }

        sc.close();
    }
}