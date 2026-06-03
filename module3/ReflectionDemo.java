import java.lang.reflect.Method;

public class ReflectionDemo {
    public static void main(String[] args) {

        try {
            // Load class dynamically
            Class<?> cls = Class.forName("Student");

            System.out.println("Class Name: " + cls.getName());

            // Get all methods
            Method[] methods = cls.getDeclaredMethods();

            System.out.println("\nMethods in class:");
            for (Method m : methods) {
                System.out.println(m.getName());

                // Print parameters
                Class<?>[] params = m.getParameterTypes();
                System.out.print("Parameters: ");
                for (Class<?> p : params) {
                    System.out.print(p.getSimpleName() + " ");
                }
                System.out.println("\n");
            }

            // Create object dynamically
            Object obj = cls.getDeclaredConstructor().newInstance();

            // Call method show()
            Method m1 = cls.getMethod("show");
            m1.invoke(obj);

            // Call method display(String)
            Method m2 = cls.getMethod("display", String.class);
            m2.invoke(obj, "Shravani");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
