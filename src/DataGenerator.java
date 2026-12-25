import java.util.Arrays;
import java.util.Random;

public class DataGenerator {
    public static final int JUMLAH_DATA = 10_000;
    public static final int TAHUN_MIN = 1990;
    public static final int TAHUN_MAX = 2026;
    private static final long SEED = 42L;

    // Menghasilkan 10.000 tahun terbit dengan Random(42).
    public static int[] generateData() {
        Random random = new Random(SEED);
        int[] data = new int[JUMLAH_DATA];

        for (int i = 0; i < data.length; i++) {
            data[i] = TAHUN_MIN
                    + random.nextInt(TAHUN_MAX - TAHUN_MIN + 1);
        }
        return data;
    }

    // Mengambil n elemen pertama dari data utama.
    public static int[] firstN(int[] data, int n) {
        if (n < 1 || n > data.length) {
            throw new IllegalArgumentException("Ukuran data tidak valid: " + n);
        }
        return Arrays.copyOf(data, n);
    }

    public static void main(String[] args) {
        int[] data = generateData();

        System.out.println("======================================");
        System.out.println("       DATA GENERATOR PERPUSTAKAAN");
        System.out.println("======================================");
        System.out.println("Studi kasus : Perpustakaan");
        System.out.println("Atribut     : Tahun Terbit");
        System.out.println("Rentang     : " + TAHUN_MIN + "-" + TAHUN_MAX);
        System.out.println("Jumlah data : " + data.length);

        System.out.println("\n20 data pertama:");
        for (int i = 0; i < 20; i++) {
            System.out.print(data[i] + (i == 19 ? "\n" : " "));
        }

        int min = data[0];
        int max = data[0];
        for (int value : data) {
            if (value < min) min = value;
            if (value > max) max = value;
        }

        System.out.println("Nilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);
        System.out.println("\nUkuran eksperimen: 100, 1000, 5000, 10000");

        int[] sizes = {100, 1_000, 5_000, 10_000};
        for (int size : sizes) {
            int[] subset = firstN(data, size);
            System.out.println("Dataset " + size + " elemen berhasil dibuat.");
        }
        System.out.println("======================================");
    }
}
