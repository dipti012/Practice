//*Digit Reversal:** Accept a three-digit number and reverse it using arithmetic operators only.
import java.util.Scanner;
public class Example33{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a three digit number");
        int num = sc.nextInt();
int last = num % 10;
        int middle = (num / 10) % 10;
        int first = num / 100;

        System.out.println("reverse num:" + ((last*100)+(middle*10)+(first)));
    }
}