import java.util.Scanner;

public class ProductTester {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah produk: ");
        int maxSize = in.nextInt();
        in.nextLine(); // buang enter

        Product[] products = new Product[maxSize];

        // input produk satu per satu
        for (int i = 0; i < maxSize; i++) {
            System.out.println("\nInput data produk ke-" + (i + 1));
            addInventory(products, in, i);
        }

        // tampilkan daftar produk
        System.out.println("\n=== Daftar Produk ===");
        for (Product p : products) {
            System.out.println(p);
            System.out.println();
        }

        in.close();
    }

    public static void addInventory(Product[] products, Scanner in, int i) {
        int stockChoice = -1;
        do {
            try {
                System.out.println("1: CD");
                System.out.println("2: DVD");
                System.out.print("Masukkan tipe produk: ");
                stockChoice = in.nextInt();
                in.nextLine(); // buang enter
                if (stockChoice < 1 || stockChoice > 2) {
                    System.out.println("Hanya angka 1 atau 2 yang diperbolehkan!");
                    stockChoice = -1;
                }
            } catch (Exception e) {
                System.out.println("Incorrect data type entered!");
                in.nextLine(); // bersihin buffer
            }
        } while (stockChoice == -1);

        if (stockChoice == 1) {
            // Input CD
            System.out.print("Masukkan nama CD: ");
            String name = in.nextLine();

            System.out.print("Masukkan nama artis: ");
            String artist = in.nextLine();

            System.out.print("Masukkan nama label rekaman: ");
            String label = in.nextLine();

            System.out.print("Masukkan jumlah lagu: ");
            int numSongs = in.nextInt();

            System.out.print("Masukkan jumlah persediaan: ");
            int qty = in.nextInt();

            System.out.print("Masukkan harga: ");
            double price = in.nextDouble();

            System.out.print("Masukkan nomor item: ");
            int item = in.nextInt();
            in.nextLine();

            products[i] = new CD(item, name, qty, price, artist, numSongs, label);

        } else if (stockChoice == 2) {
            // Input DVD
            System.out.print("Masukkan nama DVD: ");
            String name = in.nextLine();

            System.out.print("Masukkan nama studio film: ");
            String studio = in.nextLine();

            System.out.print("Masukkan nilai usia: ");
            int ageRating = in.nextInt();

            System.out.print("Masukkan durasi dalam menit: ");
            int duration = in.nextInt();

            System.out.print("Masukkan jumlah persediaan: ");
            int qty = in.nextInt();

            System.out.print("Masukkan harga: ");
            double price = in.nextDouble();

            System.out.print("Masukkan nomor item: ");
            int item = in.nextInt();
            in.nextLine();

            products[i] = new DVD(item, name, qty, price, duration, ageRating, studio);
        }
    }
}
