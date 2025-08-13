public class Pattern30 {
    public static void main(String[] args) {
        int n=5;
        for (int rows = 1; rows <= n; rows++) {
            for (int spaces = 0; spaces < n-rows; spaces++) {
                System.out.print("  ");
            }
            for(int col=rows;col>=1;col--)
            {
                System.out.print(col + " ");
            }
            for (int col = 2; col <=rows; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }
}
