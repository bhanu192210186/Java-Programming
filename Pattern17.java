public class Pattern17 {
    public static void main(String[] args) {
        int n=4;
        for (int rows = 1; rows < 2*n; rows++) {
            if(rows<n)
            {
                for(int s=0;s<=n-rows;s++)
                {
                    System.out.print("  ");
                }
            }
            else
            {
                for (int s = 0; s <= rows-n; s++) {
                    System.out.print("  ");
                }
            }
            if(rows<=n)
            {
                for (int j = rows; j > 0; j--) {
                    System.out.print(j+" ");
                }
                for (int k = 2; k <= rows; k++) {
                    System.out.print(k+" ");
                }
            }
            else
            {
                for(int j=2*n-rows;j>0;j--)
                {
                    System.out.print(j+" ");
                }
                for (int k = 2; k <=2*n-rows ; k++) {
                    System.out.print(k+" ");
                }
            }
            System.out.println();
        }
    }
}
