import java.util.Scanner;

public class VaryAddPeriod {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;a[i++]=sc.nextInt());
        int lim=sc.nextInt();
        System.out.println(maxAdds(a,lim));
    }
    public static int maxAdds(int[] a,int lim)
    {
        int c=0,tu=0;
        for(int ad:a)
        {
            if(tu<=lim)
            {
                tu+=ad;
                c++;
            }
            else
            {
                break;
            }
        }
        return c;
    }
}
