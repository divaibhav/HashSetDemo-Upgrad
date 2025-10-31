import java.util.HashSet;

public class StringSetDemo {
    public static void main(String[] args) {
        HashSet<String> strings = new HashSet<>();
        strings.add("Vaibhav");
        strings.add("Ramesh");
        strings.add("Suresh");
        strings.add("Mahesh");
        strings.add("Vikas");
        strings.add("Kalyan");

        System.out.println("strings.size() = " + strings.size());

        System.out.println("strings.contains(\"Vaibhav\") = " + strings.contains("Vaibhav"));
        System.out.println("strings = " + strings);
        strings.clear();
        System.out.println("strings = " + strings);

    }
}
