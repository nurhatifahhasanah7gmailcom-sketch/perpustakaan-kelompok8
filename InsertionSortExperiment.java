import java.util.Arrays;

public class InsertionSortExperiment {
    private static final int[] SIZES = {100, 1_000, 5_000, 10_000};
    private static final int REPEATS = 5;

    private static int[] makeCondition(int[] source, String condition) {
        int[] result = Arrays.copyOf(source, source.length);

        if ("ASCENDING".equals(condition)) {
            Arrays.sort(result);
        } else if ("DESCENDING".equals(condition)) {
            Arrays.sort(result);
            for (int left = 0, right = result.length - 1;
                 left < right; left++, right--) {
                int temp = result[left];
                result[left] = result[right];
                result[right] = temp;
            }
        }
        // RANDOM: biarkan urutan hasil DataGenerator.
        return result;
    }

    public static void main(String[] args) {
        int[] masterData = DataGenerator.generateData();

        System.out.println("ALGORITMA: INSERTION SORT");
        System.out.println("Pengulangan: " + REPEATS + " kali");
        System.out.println("Waktu tidak mencakup pencetakan/input-output.");
        System.out.println();
        System.out.println("Algoritma,Ukuran,Kondisi,Rata-rata waktu (ns),Rata-rata perbandingan");

        String[] conditions = {"RANDOM", "ASCENDING", "DESCENDING"};

        for (int size : SIZES) {
            int[] prefix = DataGenerator.firstN(masterData, size);

            for (String condition : conditions) {
                int[] original = makeCondition(prefix, condition);
                long totalTime = 0;
                long totalComparisons = 0;

                for (int repeat = 0; repeat < REPEATS; repeat++) {
                    // Salinan dibuat sebelum timer agar waktu penyalinan tidak dihitung.
                    int[] working = Arrays.copyOf(original, original.length);

                    long startTime = System.nanoTime();
                    long comparisons = InsertionSort.sortAndCount(working);
                    long endTime = System.nanoTime();

                    totalTime += (endTime - startTime);
                    totalComparisons += comparisons;

                    // Validasi hasil di luar area pengukuran waktu.
                    if (!isAscending(working)) {
                        throw new IllegalStateException("Hasil sorting tidak ascending.");
                    }
                }

                long averageTime = totalTime / REPEATS;
                long averageComparisons = totalComparisons / REPEATS;

                System.out.println("Insertion Sort," + size + "," + condition
                        + "," + averageTime + "," + averageComparisons);
            }
        }
    }

    private static boolean isAscending(int[] data) {
        for (int i = 1; i < data.length; i++) {
            if (data[i - 1] > data[i]) return false;
        }
        return true;
    }
}
