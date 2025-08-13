public class SingleDigitSum {
    public static void main(String[] args) {
        int n=9875;
        int s=sum(n);
        int c=digCount(s);
        while(c>1)
        {
            s=sum(s);
            c=digCount(s);
        }
        System.out.println(s);
    }
    public static int digCount(int  n)
    {
        int c=0;
        while(n!=0)
        {
            int rem=n%10;
            c++;
            n=n/10;
        }
        return c;
    }
    public static int sum(int n)
    {
        int s=0;
        while(n!=0)
        {
            int rem=n%10;
            s=s+rem;
            n=n/10;
        }
        return s;
    }
}
