public class Pattern3ReverseOf2 {
    public static void main(String[] args) {
        int n=5;
        for(int rows=0;rows<n;rows++)
        {
            for(int cols=1;cols<= n-rows;cols++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
