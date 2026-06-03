import java.util.ArrayList;
import java.util.Scanner;

public class StudentList {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            list.add(sc.nextLine());
        }

        System.out.println("Students:");
        for (String name : list) {
            System.out.println(name);
        }
    }
}
