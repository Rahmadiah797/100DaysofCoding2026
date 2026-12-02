
import java.util.Scanner;

public class Day92{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka desimal: ");
        double angka = input.nextDouble();

        System.out.println("Ceil  : " + Math.ceil(angka));
        System.out.println("Floor : " + Math.floor(angka));
        System.out.println("Round : " + Math.round(angka));

        input.close();
    }
}
