public class binaryNumber {

    public static void main(String[] args) {
        long binary1 = 1010, binary2 = 1101;
        int i = 0, reminder = 0;
        long[] sum = new long[20];

        while (binary1 != 0 || binary2 != 0) {
            sum[i++] = (binary1 % 10 + binary2 % 10 + reminder) % 2;
            reminder = (int) (binary1 % 10 + binary2 % 10 + reminder) / 2;
            // binary1 = binary1 / 10;
            binary1 /= 10;
            // binary2 = binary2 / 10;
            binary2 /= 10;            
        }
        if(reminder != 0) {
            sum[i++] = reminder;
        }
        --i;
        System.out.print("Sum of two binary number: ");

        while (i >= 0) {
            System.out.print(sum[i--]);
        }
    }

}