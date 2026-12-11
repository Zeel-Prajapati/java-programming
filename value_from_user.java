import java.util.Scanner;
public class value_from_user {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();   // reads a full line

        System.out.println("Hello, " + name);
        sc.close();
    }
}