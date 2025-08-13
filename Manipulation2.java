import java.util.Scanner;

public class Manipulation2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        char[] a=s1.toCharArray();
        for(int i=0,j=s1.length()-1;i<j;i++,j++)
        {
            char temp=a[i];
            a[i]=a[j];
            a[j]=temp;
        }
        System.out.println(new String(a));
    }
}
