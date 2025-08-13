import java.util.Scanner;

public class BalString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        System.out.println(countBalanceString(s));
    }
    public static int countBalanceString(String s)
    {
        int co=0,b=0;
        for(char c:s.toCharArray())
        {
            if(c=='R')
                b++;
            else
                b--;
            if(b==0) co++;
        }
        return co++;
    }
}
