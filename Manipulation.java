import java.util.Scanner;

public class Manipulation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String[] s2=s1.split(" ");
        String res="";
        for(int i=0;i<s2.length;i++)
        {
            res=s2[i]+" "+res;
        }
        System.out.println(res);
    }
}
