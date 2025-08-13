import java.util.Scanner;

public class Fun_string {
    public static void main(String[] args) {
        Scanner in=  new Scanner(System.in);
        System.out.println("Enter your name:");
        String message=in.nextLine();
        String result=greet(message);
        System.out.println(result);
    }
    static String greet(String mess)
    {
        return "Hello "+mess ;
    }
}
