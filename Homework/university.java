
import java.util.Scanner;
public class university {
    public static void main(String args[]) {
        Scanner A = new Scanner(System.in);

        System.out.println("Enter your name:");
        String Name = A.nextLine();

        System.out.println("Enter your department:");
        String Department = A.nextLine();

        System.out.println("Enter your college:");
        String College = A.nextLine();

        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + Name);
        System.out.println("Department: " + Department);
        System.out.println("College: " + College);
        A.close();


        

    }
}
