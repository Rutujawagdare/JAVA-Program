import java.util.Scanner;

public class EqualsIgnoreCaseDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // Comparing strings ignoring case
        if (str1.equalsIgnoreCase(str2)) {
            System.out.println("Both strings are equal (ignoring case).");
        } else {
            System.out.println("Both strings are not equal.");
        }

        sc.close();
    }
}