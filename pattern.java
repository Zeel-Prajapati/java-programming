import java.util.Scanner;
public class pattern {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Column: ");
        int Column = sc.nextInt();

        System.out.print("Enter Row: ");
        int rows = sc.nextInt();
        
        for (int i = 0; i >= rows; i++) {
            for (int j = Column ; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
