public class NewtonRaphsonSqrt {
    public static void main(String[] args) {
        int n=40;
        System.out.println(root(n));
    }
    public static double root(int n)
    {
        double x=n,root;
        while(true)
        {
          root=0.5*(x+(n/x));
          if(Math.abs(root-x)<0.5)
          {
              break;
          }
          x=root;
        }
        return root;
    }
}
