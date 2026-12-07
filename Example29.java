//**Product Discount Calculator**

    //Accept the original price and discount percentage. Calculate the discount amount and final selling price.
    import java.util.Scanner;
    public class Example29{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("enter a price of product:");
            double price = sc.nextDouble();
            System.out.println("enter a discount percentage:");
            double discountPercent = sc.nextDouble();
            double discountAmount = (price*discountPercent)/100;
            double finalPrice = price - discountAmount;
            System.out.println("discount amount:" + discountAmount);
            System.out.println("final price:" + finalPrice );
        }    }
