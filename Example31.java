//33\. **Type Conversion:** Accept an integer from the user and convert it into:

//- double
//- float
//- String

//Display the converted values.
import java.util.Scanner;
public class Example31{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a integer:");
        int num = sc.nextInt();
        double num1 = (double)num;
        float num2 = (float)num;
        String num3 = String.valueOf(num);
        System.out.println("num:" + num1);
        System.out.println("num:" + num2);
    System.out.println("num:" + num3);


    }

}
