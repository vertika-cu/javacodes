import java.util.Scanner;

public class age_check_simplefunction {
    static void age_check(){
        Scanner sc=new Scanner(System.in);
        int age;
        System.out.println("Enter your age");
        age=sc.nextInt();
        if(age>=18){
            System.out.println("Adult");
        }
        else{
            System.out.println("Child");
        }
    }
    static void main(){
        age_check();
    }
}
