import java.util.Scanner;

public class RevString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String s=sc.next();
        String a=" ";
        for (int i = s.length()-1; i >=0; i--) {
//            System.out.print(s.charAt(i));
            a=a+s.charAt(i);
        }
        System.out.println(a);
    }
}