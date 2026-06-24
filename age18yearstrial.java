import java.util.Scanner;

public class age18yearstrial {
    static void main() {
        Scanner umar=new Scanner(System.in);
        int age;
        System.out.println("Enter your age");
        age=umar.nextInt();
        if(age>=18){
            System.out.println("You can vote");
        }
        else{
            System.out.println("you can't vote");

        }
    }
}
