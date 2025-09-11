import java.util.Vector;

public class vector {
    public static void main(String[] args) {
        Vector<String> vt=new Vector<>();
        vt.add("First");
        vt.add("Second");
        vt.add(1,"Fourth");
        System.out.println(vt.capacity());
        System.out.println(vt.size());

    }
}

