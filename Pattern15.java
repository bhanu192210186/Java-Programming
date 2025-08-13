public class Pattern15 {
    public static void main(String[] args) {
        int n=4;
        for(int i=0;i<n-1;i++)
        {
            for(int space=0;space<n-i;space++)
            {
                System.out.print(" ");
            }
            System.out.print("*");
            if(i>0)
            {
                if(i==1)
                {
                    System.out.print(" ");
                }
                else
                {
                    for(int s=0;s<i*2-1;s++)
                    {
                        System.out.print(" ");
                    }
                }
                System.out.print("*");
            }
            System.out.println();
        }
        for(int a=0;a<n;a++)
        {
            for(int s1=0;s1<=a;s1++)
            {
                System.out.print(" ");
            }
            System.out.print("*");
            for(int s2=0;s2<(n-a)*2-3;s2++)
            {
                System.out.print(" ");
            }
            if(a!=n-1)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
