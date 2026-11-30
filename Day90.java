import java.util.Scanner;

public class Day90{

    static void tampilkanNama(String nama) {
        System.out.println("Nama saya: " + nama);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        tampilkanNama(nama);

        input.close();
    }
}
