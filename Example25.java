//26. **Average Speed Calculator**

  //  Accept distance in kilometers and time in hours.
  //  Calculate average speed in km/hr.

   // Formula: Speed = Distance / Time
import java.util.Scanner;
   public class Example25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a distance in kilometer:");
        int distance = sc.nextInt();
        System.out.print("Enter a time in hours:");
        int time = sc.nextInt();
        int speed = distance/time;
        System.out.println(speed +"km/hr");
        


    }
    
}
