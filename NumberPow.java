public class NumberPow {
    public static void main(String[] args) {
        System.out.println(power(3,2));
    }
    public static int power(int n,int c)
    {
        if(c==0)
        {
            return 1;
        }
        return n*power(n,--c);
    }
}
