import java.util.Scanner;

public class KasirGlowUpCosmetics {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaProduk = "";
        int harga = 0, jumlah, total;
        double diskon = 0, totalBayar = 0;
        int bayar;
        char lanjut = 'y';

        System.out.println("=== Toko Kosmetik ===");

        do {
            System.out.println("\nNama Produk:");
            System.out.println("1. Lipstik  - Rp25000");
            System.out.println("2. Lotion   - Rp55000");
            System.out.println("3. Sunscreen - Rp27000");
            System.out.println("4. Parfum  - Rp17000");
            System.out.println("5. Facial Wash  - Rp23000");
            System.out.print("Pilih barang (1-5): ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1 -> { namaProduk = "Lipstik"; harga = 25000; }
                case 2 -> { namaProduk = "Lotion"; harga = 55000; }
                case 3 -> { namaProduk = "Sunscreen"; harga = 27000; }
                case 4 -> { namaProduk = "Parfum"; harga = 17000; }
                case 5 -> { namaProduk = "Facial Wash"; harga = 23000; }
                default -> {
                    System.out.println("Pilihan tidak valid!");
                    continue;
                }
            }

            System.out.print("Masukkan jumlah produk: ");
            jumlah = input.nextInt();
            total = harga * jumlah;
            totalBayar += total;

            System.out.println("Subtotal untuk " + namaProduk + ": Rp" + total);
            System.out.print("Apakah ingin belanja lagi? (y/t): ");
            lanjut = input.next().charAt(0);
        } while (lanjut == 'y' || lanjut == 'Y');

        if (totalBayar >= 100000) diskon = 0.12;
        else if (totalBayar >= 50000) diskon = 0.06;

        double totalAkhir = totalBayar - (totalBayar * diskon);

        System.out.println("\n===== STRUK PEMBAYARAN =====");
        System.out.println("Total Belanja : Rp" + totalBayar);
        System.out.println("Diskon        : " + (diskon * 100) + "%");
        System.out.println("Total Bayar   : Rp" + totalAkhir);
        System.out.println("======================================");

        System.out.print("Masukkan uang pembayaran: ");
        bayar = input.nextInt();

        System.out.println("Kembalian     : Rp" + (bayar - totalAkhir));
        System.out.println("=== Terima Kasih Telah Berbelanja! ===");

        input.close();
    }
}