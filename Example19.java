//**Logical Operators:** Accept two integer values and check whether:
   // - Both numbers are positive.
   // - At least one number is positive.
    //- Both numbers are even.
import java.util.Scanner;
    public class Example19 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a first number:");
                int num1 = sc.nextInt();
                System.out.println("Enter a second number:");
                
                int num2 = sc.nextInt();
                if(num1>=0 && num2>=0){
                    System.out.println("both number are positive");
                }else {
                System.out.println("both number is not positive");
                }if(num1>=0 || num2<0){
                    System.out.println("one number is positive");
                }else{
                    System.out.println("the num is negative");
                }if(num1%2==0 && num2%2==0){
                    System.out.println("both num is even");
                }else{
                    System.out.println("non num is even");
                }
                }



            }
        
<<<<<<< HEAD
=======
    





````
>>>>>>> 7a840d69e5fedb35c76a0917e03e5e865ab8e054
