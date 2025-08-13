public class Pattern2LeftAngledTriangle {
    public static void main(String[] args) {
        int n=5;
        for(int rows=0;rows<n;rows++)
        {
            for(int cols=0;cols<=rows;cols++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
