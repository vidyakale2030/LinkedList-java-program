import java.util.Scanner;
public class AllLoops {
    static void main(String[] args) {
       // Scanner sc = new Scanner(System.in);
//        boolean a = true;
//        boolean b = false;
//        if (a == true || b == false) {
//            System.out.println("yes");
//        }
//            else {
//                System.out.println("no");
//            }
//        int age = 37;
//        if (age > 55) {
//            System.out.println("you are experinced");
//
//        } else if (age > 45) {
//            System.out.println("your are semi experinced");
//        } else if (age > 36) {
//            System.out.println("you are semi semi experinced");
//        } else {
//            System.out.println("you are not experinced");
//
//        }
        int age = 18;
        System.out.println("enter your age");
        Scanner sc = new Scanner(System.in);
       age = sc.nextInt();
       switch(age ) {
           case 18:
               System.out.println("you are going to become adult");
               break;
           case 25:
               System.out.println("you are going to join a job");
               break;

           case 60:
               System.out.println("you are going to get retired");
               break;
           default:
               System.out.println("enjoy your life");
       }
    }
}
