import java.util.Scanner;
public class QuotientRemainder {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Divedend: ");
        int divedend = input.nextInt();

        System.out.print("Enter Divisor: ");
        int divisor = input.nextInt();

        int quotient = divedend / divisor;
        int remainder = divedend % divisor;

        System.out.println("Quotient: " + quotient);
        System.out.println("Remainder: " + remainder);

        input.close();
    }
}