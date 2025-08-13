public class Pattern7 {
    public static void main(String[] args) {
        int n=5;
        for(int rows=0;rows<n;rows++)
        {
            for(int space=0;space<=rows;space++)
            {
                System.out.print(" ");
            }
            for(int col=0;col<n-rows;col++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
