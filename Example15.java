//**Even or Odd:** Accept an integer and determine whether it is even or odd using the modulus operator.
import java.util.Scanner;
public class Example15{

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number :");
    int num = sc.nextInt();
    if(num%2==0){
        System.out.println("even");
    }else{
        System.out.println("odd");
    }
    }
    }
