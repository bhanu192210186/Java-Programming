import java.util.Scanner;

public class StrPal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();
        String s2="";
        for(int i=0;i<s1.length();i++)
        {
            s2=s1.charAt(i)+s2;
        }
        if(s1.equals(s2))
        {
            System.out.println("it is a palindrome");
        }
        else
        {
            System.out.println("it is not a palindrome");
        }
    }
}
