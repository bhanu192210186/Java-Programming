public class Pattern20 {
    public static void main(String[] args) {
        int n=5;
        for(int i=0;i<n;i++)
        {
            if(i==0 || i==n-1)
            {
                int k=1;
                while(k<n-(n/5))
                {
                    System.out.print("*");
                    k++;
                }
            }
            System.out.print("*");
            for(int s=0;s<n/2;s++)
            {
                System.out.print(" ");
            }
            if(i>0 && i<n-1)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
