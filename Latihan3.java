import java.util.Scanner;

public class Latihan3{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double makan, transport, belanja;
        double total, diskon, bayar;

        //input
        System.out.print("Masukkan Pengeluaran Makan:");
        makan = input.nextDouble();

        System.out.print("Masukkan Pengeluaran Transport:");
        transport = input.nextDouble();

        System.out.print("Masukkan Pengeluaran Belanja:");
        belanja = input.nextDouble();

        //proses
        total = makan + transport + belanja;
        diskon = total * 10/100;
        bayar = total - diskon;

        //output
        System.out.println("\n===HASIL===");
        System.out.println("Total Sebrlum Diskon:" + total);
        System.out.println("Diskon(10%):" + diskon);
        System.out.println("Total Setelah Diskon:" + bayar);

           input.close(); // Tutup Scanner
    }
}