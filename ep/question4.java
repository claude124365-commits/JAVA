//wap to accept marks of 5 subjects AND calculate a grade and display output
package ep;
import java.util.Scanner;
public class question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1, m2, m3, m4, m5;
        int total;
        double percentage;
        System.out.println("Enter marks of 5 subjects:");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
        m4 = sc.nextInt();
        m5 = sc.nextInt();
        total = m1 + m2 + m3 + m4 + m5;
        percentage = total / 5.0;
        int grade = (int)percentage / 10;
        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage);
        switch(grade)
        {
            case 1:
                System.out.println("Grade A");
                break;
            case 2:
                System.out.println("Grade B");
                break;
            case 3:
                System.out.println("Grade C");
                break;
            case 4:
                System.out.println("Grade D");
                break;
            case 5:
                System.out.println("Grade E");
                break;
            default:
                System.out.println("Fail");
        }
    }
}

    