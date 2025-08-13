import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        System.out.println("Enter the fruit name:");
        Scanner input=new Scanner(System.in);
        String fruit=input.nextLine();
        switch (fruit)
        {
            case "Mango" -> System.out.println("King of Fruits");
            case "Apple"-> System.out.println("Red color fruit");
            case "Orange" -> System.out.println("A round fruit");
            case "Grapes" -> System.out.println("Small fruit");
            default -> System.out.println("Enter a valid fruit");
        }
    }
}
