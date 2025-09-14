import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        Set<String> c = new TreeSet<>();

        c.add("<z");
        c.add("aa");
        c.add("aa");
        c.remove("aa");
        c.add("ss");
        System.out.println(c);
        int i = 2.0f;
    }
}