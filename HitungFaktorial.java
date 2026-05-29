import java.util.Scanner;

public class HitungFaktorial {

    // Method Rekursif untuk menghitung faktorial
    public static int hitungFaktorialRekursif(int n) {
        // Base case: jika n adalah 0 atau 1, maka hasil faktorialnya adalah 1
        if (n == 0 || n == 1) {
            return 1;
        }
        // Recursion case: n * faktorial (n - 1)
        else {
            return n * hitungFaktorialRekursif(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM HITUNG FAKTORIAL REKURSIF ===");
        
        // Input angka dari user
        System.out.print("Masukkan angka yang akan dihitung faktorialnya: ");
        int angka = input.nextInt();

        // Validasi jika user memasukkan angka negatif
        if (angka < 0) {
            System.out.println("Faktorial tidak didefinisikan untuk bilangan negatif!");
        } else {
            // Memanggil fungsi rekursif
            int hasil = hitungFaktorialRekursif(angka);
            
            // Menampilkan hasil akhir
            System.out.println("\n*** Hasil Perhitungan ***");
            System.out.println(angka + "! (Faktorial dari " + angka + ") adalah : " + hasil);
        }

        input.close();
    }
}
