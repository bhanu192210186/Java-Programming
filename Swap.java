public class Swap {
    public static void main(String[] args) {
        int a=5,b=6;
        a=a^b^(b=a);
        System.out.println(a+" "+b);
    }
}
