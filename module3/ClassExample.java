public class ClassExample {

    public void greet() {
        System.out.println("Hello from Java Bytecode");
    }

    public static void main(String[] args) {
        ClassExample obj = new ClassExample();
        obj.greet();
    }
}
