import java.util.Scanner;

public class job02 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("Enter a name");
        String n = reader.nextLine();
        reader.close();
        System.out.println("Hello " + n);
    }
}
