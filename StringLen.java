import java.util.Scanner;

public class StringLen {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String a=sc.next();
        int count=0;
        char[] arr=a.toCharArray();
        for(char b:arr)
        {
            count++;
        }
        System.out.println(count);
    }
}
