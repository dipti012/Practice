<<<<<<< HEAD
//
=======
//24. **Time Converter**

    //Accept time in seconds
     //and convert it into hours, minutes, and remaining seconds.
import java.util.Scanner;
     public class Example23 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a time in seconds:");
            int totalSeconds = sc.nextInt();
            System.out.println("hours:" + totalSeconds/3600);
            System.out.println("min:" + (totalSeconds%3600)/60);
            System.out.println("remaining seconds:" + totalSeconds%60);

        }
    
}
>>>>>>> b6fc47968777b46fb8d398838e1e8d82ecc24c1a
