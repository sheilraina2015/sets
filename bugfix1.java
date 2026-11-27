import java.util.HashSet;

public class bugfix1{
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        names.add("Ayaan");
        names.add("Mira");
        names.add("Ayaan");

        System.out.println(names.size());
    }
}
