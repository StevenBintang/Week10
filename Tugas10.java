import java.util.Scanner;

public class Tugas10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];

        // --- Soal 1: 
        System.out.println("=== Soal 1: Jumlah dan Rata-rata ===");
        for (int i = 0; i < a.length; i++) {
            System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }

        int jumlah = 0;
        for (int i = 0; i < a.length; i++) {
            jumlah += a[i];
        }
        double rataRata = (double) jumlah / a.length;
        System.out.println("Jumlah    : " + jumlah);
        System.out.println("Rata-rata : " + rataRata);

        // --- Soal 2: 
        System.out.println("\n=== Soal 2: Elemen Genap ===");
        boolean adaGenap = false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                System.out.println("Indeks " + i + " -> " + a[i]);
                adaGenap = true;
            }
        }
        if (!adaGenap) {
            System.out.println("Tidak ada elemen genap.");
        }

        // --- Soal 3: 
        System.out.println("\n=== Soal 3: Terbesar dan Terkecil ===");
        int maks = a[0];
        int idxMaks = 0;
        int min = a[0];
        int idxMin = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] > maks) {
                maks = a[i];
                idxMaks = i;
            }
            if (a[i] < min) {
                min = a[i];
                idxMin = i;
            }
        }
        System.out.println("Terbesar : " + maks + " (indeks " + idxMaks + ")");
        System.out.println("Terkecil : " + min + " (indeks " + idxMin + ")");

        // --- Soal 4: 
        System.out.println("\n=== Soal 4: Pencarian Linear ===");
        System.out.print("Masukkan angka yang dicari: ");
        int cari = sc.nextInt();
        int posisi = -1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == cari) {
                posisi = i;
                break;
            }
        }
        if (posisi != -1) {
            System.out.println("Angka " + cari + " ditemukan di indeks " + posisi);
        } else {
            System.out.println("Angka " + cari + " tidak ditemukan.");
        }

        sc.close();
    }
}

