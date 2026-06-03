import java.util.HashMap;
import java.util.Scanner;

public class StudentMap {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        map.put(1, "Amit");
        map.put(2, "Ravi");
        map.put(3, "Sita");

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        if (map.containsKey(id))
            System.out.println("Name: " + map.get(id));
        else
            System.out.println("Not found");
    }
}
