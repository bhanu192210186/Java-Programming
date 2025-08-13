import java.util.Scanner;
public class SmallestLetterGreatestAfterTarget {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=in.nextInt();
        in.nextLine();
        System.out.println("Enter the elements in array:");
        char[] letters= new char[n];
        String input=in.nextLine();
        for(int i=0;i<n;i++)
        {
            letters[i]=input.charAt(i);
        }
        System.out.println("enter the target:");
        char target=in.next().charAt(0);
        char ans=nextGreatestLetter(letters,target);
        System.out.println(ans);
    }
        static char nextGreatestLetter(char[] letters, char target) {
            int start=0;
            int end=letters.length-1;
            while(start<=end)
            {
                int mid=start+(end-start)/2;
                if(target<letters[mid])
                {
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }
            }
            return letters[start % letters.length];
    }
}
