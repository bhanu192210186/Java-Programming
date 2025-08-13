public class Pattern12 {
    public static void main(String[] args) {
        int n=5;
        for(int i=0;i<n;i++)
        {
            for(int s=0;s<i;s++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<n-i;j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int m=0;m<n;m++)
        {
            for(int sp=1;sp<n-m;sp++)
            {
                System.out.print(" ");
            }
            for (int k = 0; k <=m ; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
