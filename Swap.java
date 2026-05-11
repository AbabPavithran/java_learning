public class Swap {
    public static void main(String[] args){
        int a = 3;
        int b = 4;
        int temp;

        System.out.println("a :"+a);
        System.out.println("b :"+b);

        
        temp = a+b;
        a = temp-a;
        b = temp-b;

        System.out.println("a :"+a);
        System.out.println("b :"+b);

    }
}
