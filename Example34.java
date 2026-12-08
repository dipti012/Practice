//36. **Minutes to Hours:** Accept total minutes and convert 
// them into hours and remaining minutes without using loops or conditional statements.
import java.util.Scanner;
public class Example34{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a minute");
        int min = sc.nextInt();
        System.out.println("hour:" + min/60);
        System.out.println("remaning min:" + min%60);

    }
}