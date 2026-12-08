//34. **Last Digit Extraction:** Accept a three-digit integer and extract its last digit using the modulus operator
import java.util.Scanner;
public class Example32{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a three digit integer");
        int num = sc.nextInt();
        System.out.println("extraction of last digit:" + num%10);
    }
}