public class RevNum {
    public static int countDigits(int n)
    {
        return (int)Math.log10(n)+1;
    }
    public static int reverse(int n,int d)
    {
        if(countDigits(n)==1)
        {
            return n;
        }
        return (n%10)*(int)Math.pow(10,d-1)+reverse((n/10),d-1);
    }
    public static void main(String[] args) {
        int n=1234;
        System.out.println(reverse(n,countDigits(n)));
    }
}
