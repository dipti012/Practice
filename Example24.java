
import java.util.Scanner;

//**Bank Account Calculator**

    //Accept the initial bank balance, deposited amount, and
    // withdrawn amount. Calculate and display the final balance.
public class Example24{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a initial bank balance:");
        double initialBalance = sc.nextDouble();
        System.out.print("Enter a deposite amount:");
        double dipositeAmount = sc.nextDouble();
        System.out.print("Enter a withdrawn amount:");
        double withdrawnAmount = sc.nextDouble();
        double finalBalance = initialBalance+dipositeAmount-withdrawnAmount;
        System.out.println("final balance:" + finalBalance);


    }
    
}
