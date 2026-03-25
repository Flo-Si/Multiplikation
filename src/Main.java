import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Welche Zahlen sollen multipliziert werden?");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Zahl 1: ");
        int zahl1 = scanner.nextInt();
        System.out.println("Zahl 2: ");
        int zahl2 = scanner.nextInt();
        int multi = zahl1 * zahl2;
        System.out.println("Die Multiplikation der Zahlen " + zahl1 + " und " + zahl2 + " ergibt " + multi +".");
    }
}
