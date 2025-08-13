public class Search_string {
    public static void main(String[] args) {
        String name="Bhanu Teja";
        char target='a';
        System.out.println(stringSearch2(name,target));
    }
    static boolean stringSearch(String name,char target)
    {
        if(name.length()<=0)
        {
            return false;
        }
        for(int i=0;i<name.length();i++)
        {
            if(target==name.charAt(i))
            {
                return true;
            }
        }
        return false;
    }
    static boolean stringSearch2(String name,char target)
    {
        if(name.length()<=0)
        {
            return false;
        }
        for(char c:name.toCharArray())
        {
            if(c==target)
            {
                return true;
            }
        }
        return false;
    }
}
