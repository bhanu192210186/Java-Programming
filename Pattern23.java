public class Pattern23 {
    public static void main(String[] args) {
        int n=3;
        for(int i=1;i<=n;i++)
        {
            for(int s=0;s<n-i;s++)
            {
                System.out.print(" ");
            }
            System.out.print("*");
            for(int s1=0;s1<i;s1++)
            {
                System.out.print(" ");
            }
            if(i>1)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
