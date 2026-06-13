import java.util.Scanner;

public class pesanmakanan {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] menu = {"Soto", "Rawon", "Pecel", "Bakso", "Siomay"};
        
        int[] harga = {15000, 20000, 10000, 12500, 25000};

        int total = 0;

        System.out.print("Masukkan jumlah jenis makanan yang dipesan: ");
        int jumlahPesanan = input.nextInt();

        System.out.println("\nInput makanan yang dipesan:");

        for (int i = 0; i < jumlahPesanan; i++) {

            System.out.print("Nama makanan: ");
            String nama = input.next();

            System.out.print("Jumlah porsi: ");
            int porsi = input.nextInt();

            boolean ditemukan = false;

            for (int j = 0; j < menu.length; j++) {

                if (nama.equalsIgnoreCase(menu[j])) {

                    int subtotal = harga[j] * porsi;

                    System.out.println(menu[j] + " @" + harga[j]
                            + " * " + porsi + " = " + subtotal);

                    total += subtotal;
                    ditemukan = true;
                    break;
                }
            }

            if (!ditemukan) {
                System.out.println("Menu tidak tersedia!");
            }
        }

        System.out.println("\nTotal Harga = " + total);

        input.close();
    }
}