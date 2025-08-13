import java.util.Scanner;

public class Conditional {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter the input:");
//        String in=sc.next();
//        switch (in) {
//            case "Sunday":
//                System.out.println("0");
//                break;
//            case "Monday":
//                System.out.println("1");
//                break;
//            case "Tuesday":
//                System.out.println("2");
//                break;
//            case "Wednesday":
//                System.out.println("3");
//                break;
//            case "Thursday":
//                System.out.println("4");
//                break;
//            case "Friday":
//                System.out.println("5");
//                break;
//            case "Saturday":
//                System.out.println("6");
//                break;
//            default:
//                System.out.println("Invalid input!");
//        }
//    }
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int day=sc.nextInt();
    String result=switch(day)
    {
        case 0->"Sunday";
        case 1->"Monday";
        case 2->"Tuesday";
        case 3->"Wednesday";
        case 4->"Thursday";
        case 5->"Friday";
        case 6->"Saturday";
        default -> "Invalid";
    };
    System.out.println("Day is "+result);
}
}
