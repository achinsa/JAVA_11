package Unit3;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<String> product=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no. of products");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            product.add(sc.next());
        }
        Iterator itr= product.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        product.addLast("Apple");
        product.addFirst("Lichii");
        product.add(2,"Papaya");
//
        System.out.println("The sorted list are: ");
        System.out.println(product);
        System.out.println(product.getFirst());
        System.out.println(product.getLast());

    }
}
