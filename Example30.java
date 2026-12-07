//32\. **Integer vs Double Division:** Write a program to demonstrate the difference between integer division and floating-point division.


//int a = 17;
//int b = 5;
public class Example30{
    public static void main(String[] args){
        int a =17;
        int b = 5;
        double division=(double) a/b;
        System.out.println("Integer division:" + a/b);
        System.out.println("Double division:" + division );
    }
}