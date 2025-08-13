import java.util.Scanner;

public class Practice2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=7;
        float b=3;
        // Arithmetic Operator
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);
        // Assignment Operator
        a+=5;
        a-=2;
        a*=2;
        a/=3;
        System.out.println(a);
        // Relational Operator
        int m=12,n=7;
        System.out.println(m>n);
        System.out.println(m<n);
        System.out.println(m>=7);
        System.out.println(n<=7);
        System.out.println(m==n);
        System.out.println(m!=n);
        // Logical Operator
        System.out.println(5>2 && 10<20);
        System.out.println(6>5 || 2>10);
        System.out.println(10<12 && !(12<6));
        //Ternary Operator
        int j=6;
        int k=(j<0)?7:0;
        int z=(j>0)?1:0;
        System.out.println("k:"+k+" z:"+z);
        //unary Operator
        int num1=9;
        System.out.println(num1++);// prints 9 and num will update to 10
        System.out.println(++num1); // prints 11
        int num2=8;
        int num3=num2++;
        System.out.println("num2:"+num2+" num3:"+num3);
    }
}
