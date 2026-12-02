//22. **Electricity Bill Calculator**

//    Ask the user to enter the number of electricity units
//  consumed. Calculate the bill using the following rates:

  //  \| Units consumed | Rate per unit |\
   // \|---|---:|\
   // \| First 20 units | Rs. 5 |\
 //   \| Next 30 units | Rs. 7 |\
  //  \| Remaining units | Rs. 10 |
 import java.util.Scanner;
 public class Example21{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("enter a unit:");
    
       int unit = sc.nextInt();
       if(unit==20){
       System.out.println(" Total bill amount:" + unit*5);
        } else if(unit==30){
            System.out.println("Total bill amount:" + unit*7 );
        }else{
            System.out.println("Total bill amount:" + (unit*5+unit*7+unit*10 ));
       
    }
}
 }
