import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class sorting {
    public static void main(String[] args) {
        ArrayList<Integer>al=new ArrayList<>();
        al.add(5);
        al.add(8);
        al.add(2);
        al.add(1);
        al.add(9);
        Collections.sort(al, Comparator.reverseOrder());
        System.out.println(al);

    }
}
