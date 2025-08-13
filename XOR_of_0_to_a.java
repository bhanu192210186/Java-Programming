import java.util.Scanner;

public class XOR_of_0_to_a {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a%4==0)
        {
            System.out.println(a);
        }
        else if(a%4==1)
        {
            System.out.println(1);
        }
        else if(a%4==2)
        {
            System.out.println(a+1);
        }
        else if(a%4==3)
        {
            System.out.println(0);
        }
        else
        {
            System.out.println("mistake");
        }
    }
}
