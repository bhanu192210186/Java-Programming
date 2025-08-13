public class Search_inRange {
    public static void main(String[] args) {
        int[] a={11,33,22,55,32,1};
        int target=55;
        int start=1;
        int end=4;
        System.out.println(searchRange(a,target,start,end));
    }
    static int searchRange(int[] nums,int target,int start,int end)
    {
        if(start<0 && end>nums.length)
        {
          return -1;
        }
        for(int i=start;i<=end;i++)
        {
            if(target==nums[i])
            {
                return i;
            }
        }
        return -1;
    }
}
