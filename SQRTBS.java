public class SQRTBS {
    public static void main(String[] args) {
        int n=40;
        int p=3;
        System.out.println(binary(n,p));
    }
    public static double binary(int n,int p)
    {
        int s=0;
        int e=n;
        while(s<=e)
        {
            int mid=s+(e-s)/2;
            if(mid*mid==n)
            {
                return mid;
            }
            else if(mid*mid<n)
            {
                s=mid+1;
            }
            else
            {
                e=mid-1;
            }
        }
        double sq=e;
        double incr=0.1;
        for(int i=0;i<p;i++)
        {
            while(sq*sq<=n)
            {
                sq=sq+incr;
            }
            sq-=incr;
            incr/=10;
        }
        return sq;
    }
}
