
import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {
        int a[][]= new int[2][3];
        int b [][] = new int [2][3];
        int c[][]= new int [2][3];
        Scanner input = new Scanner(System.in);
        for(int j=0;j<a.length;j++){
            for (int k=0;k<a[j].length;k++){
                a[j][k] = input.nextInt();
            }
        }
        for(int j=0;j<b.length;j++){
            for (int k=0;k<b[j].length;k++){
                b[j][k] = input.nextInt();
            }
        }
        for(int j=0;j<c.length;j++){
            for (int k=0;k<c[j].length;k++){
                c[j][k] = input.nextInt();
            }
        }
        System.out.println("The elements in the array are:");
    }
}