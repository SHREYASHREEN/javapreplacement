import java.util.Scanner;

public class Student {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter your CGPA: ");
        float cgpa = sc.nextFloat();

        System.out.println("\nDisplay Student Details");
        System.out.println("NAME : " + name);
        System.out.println("USN  : " + usn);
        System.out.println("CGPA : " + cgpa);

        sc.close();
    }
}