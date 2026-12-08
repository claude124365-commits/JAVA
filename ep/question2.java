//wap to accept a num from user if num is positive then find out the cube if num is negayive then reenter the number
    
package ep;
import java.util.Scanner;
public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num > 0) {
            int cube = num * num * num;
            System.out.println("Cube = " + cube);
        }
        else {
            System.out.print("Re-enter a positive number: ");
            num = sc.nextInt();
            int cube = num * num * num;
            System.out.println("Cube = " + cube);
        }
        sc.close();
    }
}
        

