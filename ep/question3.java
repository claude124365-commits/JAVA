//wap a program to accept a num from user and check if it is positive negative or neutrel
package ep;
import java.util.Scanner;
public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num > 0) {
            System.out.println("Number is Positive");
        }
        else if (num < 0) {
            System.out.println("Number is Negative");
        }
        else {
            System.out.println("Number is Neutral");
        }
        sc.close();
    }
}
