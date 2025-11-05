import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Get the first character
        char firstChar = input.charAt(0);

        // Replace all occurrences of firstChar (except the first one) with '$'
        String modified = firstChar + input.substring(1).replace(firstChar, '$');

        System.out.println("Modified String: " + modified);

        sc.close();
    }
}
