//wap to accept age and gender from user and display the output according to given 
//condition 1st condiyion age above 60 rate of interest 5 percent 2nd age is above 50 male 9 percent and female 9.5 percent          
package ep;
import java.util.Scanner;
public class question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //taking data from user
        System.out.print("Enter your age: "); //take input of age
        int age = sc.nextInt();
        System.out.print("Enter your gender (M/F): ");//take input of gender
        char gender = sc.next().charAt(0);
        if (age > 60) {
            System.out.println("Rate of Interest = 5%");
        }
        else if (gender == 'M' || gender == 'm') {
            System.out.println("Rate of Interest = 9%");
          }
         else if (gender == 'F' || gender == 'f') {
            System.out.println("Rate of Interest = 9.5%");
        }
        else {
            System.out.println("Invalid Gender");
        }
        sc.close();
    }
}