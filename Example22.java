//**Shopping Bill**

    //Ask the user to enter:
    //- Product name
  //  - Quantity
   // - Price per item

    //Calculate the total price, discount (10%), and final amount.
   import java.util.Scanner;
    public class Example22 {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a Product name:");
            String productName = sc.nextLine();
            System.out.print("Enter a Quantity");
            double productQuantity = sc.nextDouble();
            System.out.print("Enter a price per item");
            double productPrice = sc.nextDouble();
            double totalPrice = productQuantity*productPrice;
            double discount = (totalPrice/100)*10;
            double finalAmount = totalPrice-discount;
            System.out.println("product name:" + productName);
            System.out.println("Quantity:" + productQuantity);
            System.out.println("price:" + productPrice);
            System.out.println("total price:" + totalPrice);
            System.out.println("discount:" + discount);
            System.out.println("final amount:" + finalAmount);
            
        }    
}
