//**Positive, Negative, or Zero:** Accept a number and 
// determine whether it is positive, negative, or zero using relational operators.
import java.util.Scanner;
public class Example16{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
    int num = sc.nextInt();
    if(num >0){
        System.out.println("num is positive");
    } else if(num<0){
        System.out.println("number is negative");
    }else{
        System.out.println("number is zero");
    }
    }
}





