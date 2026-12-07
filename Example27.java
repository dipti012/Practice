<<<<<<< HEAD
//28. **Gross and Net Salary**

 //   Accept basic salary. Calculate:


//28. **Gross and Net Salary**
  //  Accept basic salary. Calculate:
   // - HRA = 20% of basic salary
    //- DA = 15% of basic salary
    //- Tax = 10% of basic salary
    //- Gross salary
    //- Net salary
    import java.util.Scanner;
    public class Example27{
        public static void main(String[] args){
            Scanner sc = new Scanner (System.in);
            System.out.println("enter a basic salary");
            double salary = sc.nextDouble();
            double har = (salary*20)/100;
            double da = (salary*15)/100;
                        double tax = (salary*10)/100;
        double grossSalary = salary+har+da+tax ;
        double netSalary = salary-har-da-tax;
        System.out.println("HAR:" + har);
        System.out.println("DA:" + da);
        System.out.println("tax:" + tax); 
System.out.println("Grosssalary:" + grossSalary);
System.out.println("Net salary:" + netSalary);        
        
        }   
         }
=======
public class Example27 {
    
}
>>>>>>> b6fc47968777b46fb8d398838e1e8d82ecc24c1a
