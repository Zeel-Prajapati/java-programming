import java.util.Scanner;
public class PowerOfNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Base: ");
        int base = input.nextInt();

        System.out.print("Enter Exponent: ");
        int exponent = input.nextInt();
        long result = 1;

        while (exponent != 0) {   
            result *= base;
            --exponent;
        }

        System.out.println("Result: " + result);
        input.close();
    }
}
