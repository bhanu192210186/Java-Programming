import java.util.Scanner;

public class CaseChecker {
    public static void main(String[] args) {
        System.out.println("Enter the character to check whether it is lowercase or not:");
        Scanner input=new Scanner(System.in);
        char ch=input.next().trim().charAt(0);
        if(ch>='a' && ch<='z')
        {
            System.out.println(ch+" is lowercase");
        }
        else
        {
            System.out.println(ch+" is uppercase");
        }
    }
}
