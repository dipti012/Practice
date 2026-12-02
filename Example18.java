//19. **Comparison:** Accept two numbers and display the results of the following comparisons:
    //- First number greater than second
    // First number less than second
    //- Both numbers equal
    //- Both numbers not equal
import java.util.Scanner;
    public class Example18 {
        public static void main(String[] args) {
            Scanner sc =  new Scanner(System.in);
            System.out.println("Enter a number:");
            int num1 = sc.nextInt();
            System.out.println("Enter a number:");
            int num2 = sc.nextInt();
            if(num1>num2){
                System.out.println("First num is greater tham second num");
            }else if(num1<num2){
                System.out.println("first num is less than second number");
            }else if(num1 == num2){
                System.out.println("number is equal");
            }else{
                System.out.println("number is not equal");
            }
            
        }
        }
    

