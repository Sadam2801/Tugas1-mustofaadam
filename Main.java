import java.util.Scanner;

public class Main {

    // DATA MENU RESTORAN
    static Menu[] daftarMenu = {
        new Menu("Nasi Padang",       25000, "Makanan"),
        new Menu("Ayam Bakar",        30000, "Makanan"),
        new Menu("Mie Goreng",        20000, "Makanan"),
        new Menu("Nasi Goreng Spesial", 28000, "Makanan"),

        new Menu("Es Teh Manis",      8000,  "Minuman"),
        new Menu("Jus Alpukat",       18000, "Minuman"),
        new Menu("Kopi Susu",         15000, "Minuman"),
        new Menu("Air Mineral",        5000,  "Minuman")
    };

    // Array untuk menyimpan pesanan (maks 4 item)
    static String[] namaPesan   = new String[4];
    static int[]    jumlahPesan = new int[4];
    static double[] hargaPesan  = new double[4];
    static int      jumlahItem  = 0;

    // MAIN METHOD
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        tampilkanJudul();
        tampilkanMenu();
        terimaPesanan(sc);
        cetakStruk();

        sc.close();
    }

    // TAMPILKAN JUDUL
    static void tampilkanJudul() {
        System.out.println("============================================");
        System.out.println("       SELAMAT DATANG DI RESTORAN NUSANTARA");
        System.out.println("============================================");
        System.out.println();
    }

    // TAMPILKAN DAFTAR MENU
    static void tampilkanMenu() {
        System.out.println("---- DAFTAR MENU MAKANAN ----");
        System.out.printf("%-3s %-25s %s%n", "No", "Nama Menu", "Harga");
        System.out.println("--------------------------------------");

        // Tampilkan makanan (tanpa loop, manual index 0-3)
        tampilkanBaris(0);
        tampilkanBaris(1);
        tampilkanBaris(2);
        tampilkanBaris(3);

        System.out.println();
        System.out.println("---- DAFTAR MENU MINUMAN ----");
        System.out.printf("%-3s %-25s %s%n", "No", "Nama Menu", "Harga");
        System.out.println("--------------------------------------");

        // Tampilkan minuman (index 4-7)
        tampilkanBaris(4);
        tampilkanBaris(5);
        tampilkanBaris(6);
        tampilkanBaris(7);

        System.out.println();
    }

    static void tampilkanBaris(int i) {
        System.out.printf("%-3d %-25s Rp %,.0f%n",
            (i + 1),
            daftarMenu[i].getNama(),
            daftarMenu[i].getHarga());
    }

    // TERIMA PESANAN
    static void terimaPesanan(Scanner sc) {
        System.out.println("============================================");
        System.out.println("  SILAKAN MASUKKAN PESANAN ANDA (MAKS 4)");
        System.out.println("  Format: [Nama Menu] = [Jumlah]");
        System.out.println("  Ketik 'selesai' untuk mengakhiri pesanan");
        System.out.println("============================================");
        System.out.println();

        // Pesanan ke-1
        if (jumlahItem < 4) {
            System.out.print("Pesanan 1: ");
            String input1 = sc.nextLine().trim();
            if (!input1.equalsIgnoreCase("selesai")) {
                prosesPesanan(input1);

                // Pesanan ke-2
                if (jumlahItem < 4) {
                    System.out.print("Pesanan 2: ");
                    String input2 = sc.nextLine().trim();
                    if (!input2.equalsIgnoreCase("selesai")) {
                        prosesPesanan(input2);

                        // Pesanan ke-3
                        if (jumlahItem < 4) {
                            System.out.print("Pesanan 3: ");
                            String input3 = sc.nextLine().trim();
                            if (!input3.equalsIgnoreCase("selesai")) {
                                prosesPesanan(input3);

                                // Pesanan ke-4
                                if (jumlahItem < 4) {
                                    System.out.print("Pesanan 4: ");
                                    String input4 = sc.nextLine().trim();
                                    if (!input4.equalsIgnoreCase("selesai")) {
                                        prosesPesanan(input4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        System.out.println();
        System.out.println("Pesanan diterima! Memproses struk...");
        System.out.println();
    }

    // PROSES INPUT PESANAN
    static void prosesPesanan(String input) {
        // Format: "Nama Menu = Jumlah"
        String[] parts = input.split("=");
        if (parts.length != 2) {
            System.out.println("  [!] Format salah, pesanan diabaikan.");
            return;
        }

        String namaInput = parts[0].trim();
        int jumlah;
        try {
            jumlah = Integer.parseInt(parts[1].trim());
        } catch (NumberFormatException e) {
            System.out.println("  [!] Jumlah tidak valid, pesanan diabaikan.");
            return;
        }

        // Cari menu yang cocok (tanpa loop — cek satu per satu)
        double hargaItem = cariHarga(namaInput);

        if (hargaItem == -1) {
            System.out.println("  [!] Menu \"" + namaInput + "\" tidak ditemukan.");
            return;
        }

        namaPesan[jumlahItem]   = namaInput;
        jumlahPesan[jumlahItem] = jumlah;
        hargaPesan[jumlahItem]  = hargaItem;
        jumlahItem++;
        System.out.println("  [✓] " + namaInput + " x" + jumlah + " ditambahkan.");
    }

    // Cari harga tanpa loop (pengecekan manual satu per satu)
    static double cariHarga(String namaInput) {
        if (daftarMenu[0].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[0].getHarga();
        if (daftarMenu[1].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[1].getHarga();
        if (daftarMenu[2].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[2].getHarga();
        if (daftarMenu[3].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[3].getHarga();
        if (daftarMenu[4].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[4].getHarga();
        if (daftarMenu[5].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[5].getHarga();
        if (daftarMenu[6].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[6].getHarga();
        if (daftarMenu[7].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[7].getHarga();
        return -1; // tidak ditemukan
    }

    // Dapatkan kategori item yang dipesan
    static String cariKategori(String namaInput) {
        if (daftarMenu[0].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[0].getKategori();
        if (daftarMenu[1].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[1].getKategori();
        if (daftarMenu[2].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[2].getKategori();
        if (daftarMenu[3].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[3].getKategori();
        if (daftarMenu[4].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[4].getKategori();
        if (daftarMenu[5].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[5].getKategori();
        if (daftarMenu[6].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[6].getKategori();
        if (daftarMenu[7].getNama().equalsIgnoreCase(namaInput)) return daftarMenu[7].getKategori();
        return "";
    }

    // HITUNG TOTAL BIAYA
    static double hitungTotal() {
        double total = 0;
        // Tanpa loop — jumlahkan manual berdasarkan jumlahItem
        if (jumlahItem >= 1) total += hargaPesan[0] * jumlahPesan[0];
        if (jumlahItem >= 2) total += hargaPesan[1] * jumlahPesan[1];
        if (jumlahItem >= 3) total += hargaPesan[2] * jumlahPesan[2];
        if (jumlahItem >= 4) total += hargaPesan[3] * jumlahPesan[3];
        return total;
    }

    // Cek apakah ada minuman dalam pesanan
    static boolean adaMinuman() {
        if (jumlahItem >= 1 && cariKategori(namaPesan[0]).equals("Minuman")) return true;
        if (jumlahItem >= 2 && cariKategori(namaPesan[1]).equals("Minuman")) return true;
        if (jumlahItem >= 3 && cariKategori(namaPesan[2]).equals("Minuman")) return true;
        if (jumlahItem >= 4 && cariKategori(namaPesan[3]).equals("Minuman")) return true;
        return false;
    }

    // Cari harga minuman pertama yang dipesan
    static double hargaMinumanPertama() {
        if (jumlahItem >= 1 && cariKategori(namaPesan[0]).equals("Minuman")) return hargaPesan[0];
        if (jumlahItem >= 2 && cariKategori(namaPesan[1]).equals("Minuman")) return hargaPesan[1];
        if (jumlahItem >= 3 && cariKategori(namaPesan[2]).equals("Minuman")) return hargaPesan[2];
        if (jumlahItem >= 4 && cariKategori(namaPesan[3]).equals("Minuman")) return hargaPesan[3];
        return 0;
    }

    static String namaMinumanPertama() {
        if (jumlahItem >= 1 && cariKategori(namaPesan[0]).equals("Minuman")) return namaPesan[0];
        if (jumlahItem >= 2 && cariKategori(namaPesan[1]).equals("Minuman")) return namaPesan[1];
        if (jumlahItem >= 3 && cariKategori(namaPesan[2]).equals("Minuman")) return namaPesan[2];
        if (jumlahItem >= 4 && cariKategori(namaPesan[3]).equals("Minuman")) return namaPesan[3];
        return "";
    }

    // CETAK STRUK PESANAN
    static void cetakStruk() {
        double totalSebelumDiskon = hitungTotal();
        double diskon10persen     = 0;
        double hargaBogoMinuman   = 0;
        String namaBogoMinuman    = "";
        boolean adaDiskon10       = false;
        boolean adaBogo           = false;

        // ---- Cek Promo BOGO > 50.000 ----
        if (totalSebelumDiskon > 50000 && adaMinuman()) {
            adaBogo          = true;
            hargaBogoMinuman = hargaMinumanPertama();
            namaBogoMinuman  = namaMinumanPertama();
        }

        // ---- Cek Diskon 10% > 100.000 ----
        if (totalSebelumDiskon > 100000) {
            adaDiskon10   = true;
            diskon10persen = totalSebelumDiskon * 0.10;
        }

        // Hitung total setelah diskon
        double totalSetelahDiskon = totalSebelumDiskon - diskon10persen - hargaBogoMinuman;
        double pajak              = totalSetelahDiskon * 0.10;
        double biayaPelayanan     = 20000;
        double totalAkhir         = totalSetelahDiskon + pajak + biayaPelayanan;

        //   CETAK STRUK 
        System.out.println("============================================");
        System.out.println("           STRUK PEMBAYARAN");
        System.out.println("         RESTORAN NUSANTARA");
        System.out.println("============================================");
        System.out.printf("%-25s %6s %12s%n", "Item", "Qty", "Subtotal");
        System.out.println("--------------------------------------------");

        // Cetak item pesanan (tanpa loop)
        if (jumlahItem >= 1) cetakItem(0);
        if (jumlahItem >= 2) cetakItem(1);
        if (jumlahItem >= 3) cetakItem(2);
        if (jumlahItem >= 4) cetakItem(3);

        System.out.println("--------------------------------------------");
        System.out.printf("%-32s Rp %,9.0f%n", "Total Pesanan:", totalSebelumDiskon);

        // Tampilkan diskon jika ada
        if (adaDiskon10) {
            System.out.printf("%-32s Rp %,9.0f%n",
                "Diskon 10%:", -diskon10persen);
        }

        if (adaBogo) {
            System.out.printf("%-32s Rp %,9.0f%n",
                "Promo BOGO (" + namaBogoMinuman + "):", -hargaBogoMinuman);
        }

        if (adaDiskon10 || adaBogo) {
            System.out.printf("%-32s Rp %,9.0f%n",
                "Total Setelah Promo:", totalSetelahDiskon);
        }

        System.out.printf("%-32s Rp %,9.0f%n", "Pajak (10%):", pajak);
        System.out.printf("%-32s Rp %,9.0f%n", "Biaya Pelayanan:", biayaPelayanan);
        System.out.println("============================================");
        System.out.printf("%-32s Rp %,9.0f%n", "TOTAL AKHIR:", totalAkhir);
        System.out.println("============================================");

        // Tampilkan info promo
        if (adaDiskon10) {
            System.out.println();
            System.out.println("  ★ Selamat! Anda mendapatkan DISKON 10%");
            System.out.println("    karena total pesanan > Rp 100.000");
        }

        if (adaBogo) {
            System.out.println();
            System.out.println("  ★ Selamat! Anda mendapatkan PROMO BOGO");
            System.out.println("    Beli 1 Gratis 1 untuk: " + namaBogoMinuman);
            System.out.println("    karena total pesanan > Rp 50.000");
        }

        if (!adaDiskon10 && !adaBogo) {
            System.out.println();
            System.out.println("  Info: Belanja > Rp 50.000 untuk promo BOGO minuman");
            System.out.println("        Belanja > Rp 100.000 untuk diskon 10%");
        }

        System.out.println();
        System.out.println("  Terima kasih telah berkunjung!");
        System.out.println("  Selamat menikmati hidangan Anda! ★");
        System.out.println("============================================");
    }

    static void cetakItem(int i) {
        double subtotal = hargaPesan[i] * jumlahPesan[i];
        System.out.printf("%-25s %3dx  Rp %,9.0f%n",
            namaPesan[i], jumlahPesan[i], subtotal);
    }
}