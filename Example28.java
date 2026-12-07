//29. **BMI Calculator**
//
  //  Accept weight in kilograms and height in meters. Calculate BMI.

    //Formula:

  //  \\[\
   // BMI = \frac{Weight}{Height \times Height}\
  //  \\]
  import java.util.Scanner;
  public class Example28{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
     System.out.println("enter a weight in kilograms");
     double weight = sc.nextDouble();
     System.out.println("enter a height in meter");
     double height = sc.nextDouble();
     double bmi = weight/(height*height);
     System.out.println("BMI:" + bmi);

  }
  }