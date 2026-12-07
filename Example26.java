//**Exam Result Calculator**

   // Accept marks in three subjects. Calculate total
   //  and average marks. Also display whether the student
   //  has scored above 40 in every subject using logical operators.
import java.util.Scanner;
public class Example26 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
                System.out.println("Enter a marks in sub1:");
        double marks = sc.nextDouble();
        System.out.println("Enter a marks in sub2:");
        double marks1 = sc.nextDouble();
        System.out.print("Enter a marks in sub 3:");
        double marks3 = sc.nextDouble();
        double totalMarks = marks+marks1+marks3;
        double averageMarks = totalMarks/3;
        System.out.println("Total marks:" + totalMarks);
        System.out.println("Average marks:" + averageMarks);

    }    
}
