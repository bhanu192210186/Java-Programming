public class Pattern5HalfRhombus {
    public static void main(String[] args) {
        int n=5;
        for (int rows = 0; rows < 2*n ; rows++) {
            if(rows<=n)
            {
                for(int cols=0;cols<rows;cols++)
                {
                    System.out.print("* ");
                }
            }
            else
            {
                for(int cols=0;cols<=2*n-rows-1;cols++)
                {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
