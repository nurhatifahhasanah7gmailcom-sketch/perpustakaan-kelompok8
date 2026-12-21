public class InsertionSort {

    // Mengurutkan array secara ascending dan mengembalikan jumlah
    // perbandingan antar-elemen (data[j] dengan key).
    public static long sortAndCount(int[] data) {
        long comparisons = 0;

        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++; // satu perbandingan dua elemen
                if (data[j] > key) {
                    data[j + 1] = data[j];
                    j--;
                } else {
                    break;
                }
            }
            data[j + 1] = key;
        }

        return comparisons;
    }
}
