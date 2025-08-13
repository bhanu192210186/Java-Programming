import java.util.Scanner;

public class StringLengthWithFun {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int len=0;
        for(char i:s.toCharArray())
        {
            len++;
        }
        System.out.println(len);
    }
}
