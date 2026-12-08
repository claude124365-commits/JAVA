//wap to accept a num from user if number is even find out the square

package ep;
import java.util.Scanner;
public class question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            int square = num * num;
            System.out.println("Square = " + square);
        }
        sc.close();
    }
}
    

