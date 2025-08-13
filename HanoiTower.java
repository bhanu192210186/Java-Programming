public class HanoiTower {
    public static void solve(int n,char source,char intermediate,char destination)
    {
        if(n==1)
        {
            System.out.println("Move disk1 from "+source+" to "+destination);
            return;
        }
        solve(n-1,source,destination,intermediate);
        System.out.println("Move disk "+n+" from "+source+" to "+destination);
        solve(n-1,intermediate,source,destination);
    }

    public static void main(String[] args) {
        int n=3;
        solve(n,'X','Y','Z');
    }
}
