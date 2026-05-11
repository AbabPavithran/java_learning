import java.util.Scanner;

public class addition {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);


        System.out.println("First number :");
        int a = sc.nextInt();

        System.out.println("Second number :");
        int b = sc.nextInt();

        int c = a+b; 
        System.out.println("Sum : "+c);


    }
}
