import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        System.out.println("Enter the number1:");
        Scanner input= new Scanner(System.in);
        int a=input.nextInt();
        System.out.println("Enter the number2:");
        int b=input.nextInt();
        System.out.println("Enter the number3:");
        int c=input.nextInt();
        int r=Math.max(a,Math.max(b,c));
        System.out.println("Result is:"+r);

    }
}
