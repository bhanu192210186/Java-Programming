import java.util.Scanner;

public class Fun_sum {
    public static void main(String[] args) {
        System.out.println("Enter the number1:");
        Scanner input=new Scanner(System.in);
        int num1=input.nextInt();
        System.out.println("Enter the number2:");
        int num2=input.nextInt();
        int res=sum(num1,num2);
        System.out.println("result is"+ res);

    }
    static int sum(int num1,int num2)
    {
        int result=num1+num2;
        return result;
    }
}
