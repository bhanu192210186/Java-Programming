public class SumDigits {
    public static void main(String[] args) {
        System.out.println(sum(12345));
    }
    public static int sum(int n)
    {
        int s=0;
        if(n==0)
        {
            return 0;
        }
        return (n%10)+sum(n/10);
    }
}
