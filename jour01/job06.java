import java.util.Scanner;

public class job06 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int [] array = new int[5];
        for (int i = 0; i < array.length; i++ ){
            System.out.println("Enter a number");
            array[i] = reader.nextInt();
        }
        int moyenne = 0;
        for (int j = 0; j < array.length ; j++) {
            moyenne = moyenne + array[j];
        }
        
        reader.close();
        moyenne = moyenne / array.length;
        System.out.println(moyenne);
    }
}