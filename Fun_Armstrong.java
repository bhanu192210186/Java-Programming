import java.util.Scanner;

public class Fun_Armstrong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        for(int i=100;i<1000;i++)
        {
            if(isArmstrong(i))
            {
                System.out.print(i+" ");
            }
        }
    }

    static boolean isArmstrong(int n) {
        int sum = 0;
        int original = n;
        while (n > 0) {
            int rem = n % 10;

            sum = sum + rem * rem * rem; // This calculates the cube of the digit
            n = n / 10;
        }
        return sum==original;
    }
}