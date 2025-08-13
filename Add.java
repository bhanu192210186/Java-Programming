public class Add {
    public void additionMultiplication(int a,int b)
    {
        System.out.println("the sum value is:"+(a+b)+" the product value is:"+a*b);
    }

    public static void main(String[] args) {
        Add obj=new Add();
        obj.additionMultiplication(5,2);
    }
}
