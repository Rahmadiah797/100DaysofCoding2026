import java.util.Scanner;

public class Day96 {
    static int a(int b) {
        return b * b;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Sisi: ");
        int a = in.nextInt();

        System.out.println("Luas: " + a(a));
    }
}
