import java.util.Scanner;

class Student {
    int roll;
    String name;
    double cgpa;
}

public class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {
            s[i] = new Student();

            System.out.println("\nEnter details of student " + (i + 1));
            System.out.print("Roll Number: ");
            s[i].roll = sc.nextInt();

            sc.nextLine(); // clear buffer
            System.out.print("Name: ");
            s[i].name = sc.nextLine();

            System.out.print("CGPA: ");
            s[i].cgpa = sc.nextDouble();
        }

        // Display student details
        System.out.println("\nStudent Details:");
        for (int i = 0; i < n; i++) {
            System.out.println("Roll: " + s[i].roll +
                    ", Name: " + s[i].name +
                    ", CGPA: " + s[i].cgpa);
        }

        // Find lowest CGPA
        double minCgpa = s[0].cgpa;
        String minName = s[0].name;

        for (int i = 1; i < n; i++) {
            if (s[i].cgpa < minCgpa) {
                minCgpa = s[i].cgpa;
                minName = s[i].name;
            }
        }

        System.out.println("\nStudent with lowest CGPA: " + minName);

        sc.close();
    }
}


