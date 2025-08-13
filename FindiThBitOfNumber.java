import java.util.Scanner;

public class FindiThBitOfNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int n=sc.nextInt();
        System.out.println(num&(1<<n-1));
    }
}
