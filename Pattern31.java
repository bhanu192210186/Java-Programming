public class Pattern31 {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<2*n;i++)
        {
            for(int j=1;j<2*n;j++)
            {
                int num=n+1-Math.min(Math.min(i,j),Math.min(2*n-i,2*n-j));
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
}
