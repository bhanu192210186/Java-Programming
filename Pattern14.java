public class Pattern14 {
    public static void main(String[] args) {
        int n=5;
        int k=1;
        for(int i=0;i<n;i++)
        {
            for(int s=0;s<i;s++)
            {
                System.out.print(" ");
            }
            if(i==0)
            {
                while(k<=n*2-1)
                {
                    System.out.print("*");
                    k++;
                }
            }
            else {
                System.out.print("*");
            }
            if(i>=0 && i<n)
            {
                for(int sp=3;sp<k-2*i;sp++)
                {
                    System.out.print(" ");
                }
            }
            if(i>0 && i<n-1)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
