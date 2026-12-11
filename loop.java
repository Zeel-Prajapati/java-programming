import java.util.Scanner;
public class loop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int i = sc.nextInt();

        for (i = 1; i <= 10; i++) {
            System.out.print(" " +i);
        }
        sc.close();
    }
}