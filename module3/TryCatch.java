import java.util.Scanner;

public class TryCatch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a,b: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        try {
            System.out.println(a / b);
        } catch (Exception e) {
            System.out.println("Error: Cannot divide by zero");
        }
    }
}
