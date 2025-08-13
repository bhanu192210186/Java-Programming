public class DSU {
    static class dsu
    {
        int[] parent;
        dsu(int n)
        {
            parent =new int[n];
            for(int i=0;i<n;i++)
            {
                parent[i]=i;
            }
        }
        public int find(int x)
        {
            if(parent[x]==x)
            {
                return x;
            }
            return find(parent[x]);
        }
        public void Union(int x,int y)
        {
           int leaderX=find(x);
           int leaderY=find(y);
           if(leaderY!=leaderX)
           {
               parent[leaderX]=leaderY;
           }
        }
    }
    public static void main(String[] args)
    {
        dsu d=new dsu(5);
        for(int i=0;i<5;i++)
        {
            System.out.print("the "+i+" its own parent"+d.find(i));
        }
    }
}
