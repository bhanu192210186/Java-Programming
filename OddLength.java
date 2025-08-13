import java.util.Scanner;
public class OddLength {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] a=str.split(" ");
        String s1="";
        int maxWord=0;
        for(String s:a)
        {
            if(s.length()>maxWord && s.length()%2==1)
            {
                maxWord=s.length();
                s1=s;
            }
        }
        System.out.println(s1);
    }
}
