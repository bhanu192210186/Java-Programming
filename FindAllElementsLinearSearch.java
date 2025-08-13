import java.util.ArrayList;

public class FindAllElementsLinearSearch {
    static ArrayList<Integer> list=new ArrayList<>();
 public static void ls(int[] arr,int t,int i)
 {
     if(i==arr.length)
     {
         return;
     }
     else if(arr[i]==t)
     {
         list.add(i);
     }
     ls(arr,t,i+1);
 }

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,5,5,6};
        ls(arr,5,0);
        System.out.println(list);
    }
}
