import java.util.Scanner;

public class job05 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = reader.nextInt();
        System.out.println("Enter a number");
        int r = reader.nextInt();
        System.out.println("Enter a number");
        int j = reader.nextInt();
        reader.close();
        System.out.println(n + r + j);
    }
}
