import java.util.Scanner;

public class Practice1 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        byte a=sc.nextByte();
        short b=sc.nextShort();
        int c=sc.nextInt();
        long d=sc.nextLong();
        float e=sc.nextFloat();
        double f=sc.nextDouble();
        boolean g=sc.nextBoolean();
        char h=sc.next().charAt(0);
        System.out.println(a+" "+b+" "+c+" "+d+" "+e+" "+f+" "+g+" "+h);
    }
}
