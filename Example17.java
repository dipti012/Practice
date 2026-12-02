//**Increment and Decrement:** Accept an integer and demonstrate the results of:
    //- `a++`
    //- `++a`
    //- `a--`
    //- `--a
    //**Increment and Decrement:** Accept an integer and demonstrate the results of:
    //- `a++`
    //- `++a`
    //- `a--`
    //- `--a
    import java.util.Scanner;
public class Example17{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
    int a = sc.nextInt();
    System.out.println("number of a++:" + a++);
    System.out.println("number of a--:" + a--);
System.out.println("number of --a:" + --a);
System.out.println("number of ++a:" + ++a);

    

    }
}