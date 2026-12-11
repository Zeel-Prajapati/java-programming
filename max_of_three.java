import java.util.Scanner;
public class max_of_three {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Value of X: ");
        int x = sc.nextInt();
        System.err.print("Enter Value of Y: ");
        int y = sc.nextInt();
        System.out.print("Enter value of Z: ");
        int z = sc.nextInt();

        int max;
        max = (x > y) ? (x > z ? x: z) : (y > z ? y : z);
        
        System.out.println("Max value is = " +max);
        sc.close();
    }
}