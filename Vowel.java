import java.util.Scanner;

public class Vowel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char c=sc.next().charAt(0);
        c=Character.toLowerCase(c);
        if(Character.isAlphabetic(c))
        {
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
            {
                System.out.println("It is a vowel");
            }
            else
            {
                System.out.println("It is a consonant");
            }
        }
    }
}
