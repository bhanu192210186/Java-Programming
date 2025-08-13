public class Fun_ArrayMax {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        int res=maximium(a);
        System.out.println(res);
    }
    static int maximium(int[] a)
    {
        if(a.length==0)
        {
            return -1;
        }
        int max=a[0];
        for(int i=1;i<a.length;i++)
        {
            if(max<a[i])
            {
                max=a[i];
            }
        }
        return max;
    }
}
