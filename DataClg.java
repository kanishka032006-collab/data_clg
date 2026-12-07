import java.util.Scanner;

public class DataClg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter register number: ");
        String registerNumber = input.nextLine();

        System.out.print("Enter department: ");
        String department = input.nextLine();

        System.out.print("Enter year: ");
        int year = input.nextInt();

        System.out.println("\nStudent Details");
        System.out.println("Name: " + name);
        System.out.println("Register Number: " + registerNumber);
        System.out.println("Department: " + department);
        System.out.println("Year: " + year);

        input.close();
    }
}
