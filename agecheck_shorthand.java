import java.util.Scanner;

public class agecheck_shorthand {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int age;
        System.out.println("Enter your age");
        age=sc.nextInt();
        String vote=(age>=18)?"You can vote":"You can't vote";
        System.out.println(vote);

    }
}
