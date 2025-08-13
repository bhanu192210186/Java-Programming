public class NthFibanocci {
    public static void main(String[] args)
    {
        System.out.println(fibo(0,1,5));
    }
    static int fibo(int a,int b,int n)
    {
        if(n==0)
        {
            return a;
        }
       if(n==1)
       {
           return b;
       }
       return fibo(b,a+b,n-1);
    }
}
