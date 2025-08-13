public class Diamond {
    public static void main(String[] args) {
        int n=5;
        for (int rows = 0; rows < 2*n; rows++) {
            int c=rows>n? 2*n-rows:rows;
            for (int spaces = 0; spaces <= n-c; spaces++) {
                System.out.print(" ");
            }
            for (int cols = 0; cols < c; cols++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
