public class Pattern13 {
    public static void main(String[] args) {
        int n=5;
        for(int i=0;i<n;i++)
        {
            for(int s=0;s<=n-i;s++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<n;j++)
            {
                if(i==n-1)
                {
                    int a=1;
                    while(a!=n+1)
                    {
                        System.out.print("*");
                        a++;
                    }
                    break;
                }
                else
                {
                    System.out.printf("*");
                    break;
                }
            }
            if(i>0 && i!=n-1)
            {
                for(int s1=0;s1<i-1;s1++)
                {
                    System.out.print("  ");
                }
            }
            if(i==n-1)
            {
                int a=1;
                while(a!=n)
                {
                    System.out.print("*");
                    a++;
                }
                break;
            }
            else if(i>0)
            {
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}
