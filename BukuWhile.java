import java.util.Scanner;

public class BukuWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double totalHarga = 0;
        double harga;

        while (true) {
            System.out.print("Masukkan harga buku (0 untuk selesai): ");
            harga = input.nextDouble();
            if (harga == 0) {
                break;
            }
            totalHarga += harga;
        }

        System.out.println("Total harga seluruh buku: " + totalHarga);
    }
}