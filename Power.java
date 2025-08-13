public class Power {
    public static void main(String[] args) {
        int a=3;
        int b=6;
        int res=1;
        while(b!=0)
        {
            if((b&1)==1)
            {
                res=res*a;
            }
            a*=a;
            b=b>>1;
        }
        System.out.println(res);
    }
}
