
import java.util.ArrayList;
import java.util.Iterator;

public class bugfix2{
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("Java");
        subjects.add("Python");

        Iterator<String> it = subjects.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
} 
    
