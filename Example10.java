
import java.util.Scanner;

//**Student Marks:** Accept marks in five subjects. Calculate and display:
   // - Total marks
    //- Average marks
    //- Percentage
    public class Example10{
      public static void main(String[] args){
         Scanner marks = new Scanner(System.in);
         System.out.println("Enter a marks of sub1:");
         double sub1 = marks.nextDouble();
         System.out.println("Enter a marks of sub2:");
         double sub2 = marks.nextDouble();
         System.out.println("Enter a marks of sub3:");
         double sub3 = marks.nextDouble();
         System.out.println("Enter a marks of sub4:");
         double sub4 = marks.nextDouble();
         System.out.println("Enter a marks of sub5:");
      double sub5 = marks.nextDouble();
          System.out.println("totalmarks:" + (sub1+sub2+sub3+sub4+sub5));
          System.out.println("Average marks:" + (sub1+sub2+sub3+sub4+sub5)/5);
          System.out.println("percentage:" + (sub1+sub2+sub3+sub4+sub5)/375*100);

          
     }
    }