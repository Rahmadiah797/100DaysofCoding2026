import java.util.Scanner;

public class Day97 {

    static int faktorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * faktorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int angka = sc.nextInt();

        System.out.println("Hasil faktorial: " + faktorial(angka));

        sc.close();
    }
}
