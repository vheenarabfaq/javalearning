import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
System.out.println("enter a number");
        int a = sc.nextInt();
        System.out.println("enter a name");
        String b = sc.next();
        System.out.println("enter a alphabet/charcater");
        char c = sc.next().charAt(0);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
