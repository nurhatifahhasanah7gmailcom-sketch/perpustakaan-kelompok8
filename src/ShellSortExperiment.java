
import java.util.Arrays;

public class ShellSortExperiment {

    private static final int[] SIZES = {
            100, 1_000, 5_000, 10_000
    };

    private static final int REPEATS = 5;

    // Membuat kondisi dataset
    private static int[] makeCondition(
            int[] source, String condition) {

        int[] result = Arrays.copyOf(
                source, source.length
        );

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

        // RANDOM menggunakan urutan asli DataGenerator
        return result;
    }

    public static void main(String[] args) {

        int[] masterData = DataGenerator.generateData();

        String[] conditions = {
                "RANDOM", "ASCENDING", "DESCENDING"
        };

        System.out.println("ALGORITMA: SHELL SORT");
        System.out.println("Pengulangan: " + REPEATS + " kali");
        System.out.println(
                "Waktu tidak mencakup pencetakan/input-output."
        );
        System.out.println();

        System.out.println(
                "Algoritma,Ukuran,Kondisi," +
                        "Rata-rata waktu (ns)," +
                        "Rata-rata perbandingan"
        );

        for (int size : SIZES) {

            int[] prefix = DataGenerator.firstN(
                    masterData, size
            );

            for (String condition : conditions) {

                int[] original = makeCondition(
                        prefix, condition
                );

                long totalTime = 0;
                long totalComparisons = 0;

                for (int repeat = 0;
                     repeat < REPEATS; repeat++) {

                    int[] working = Arrays.copyOf(
                            original, original.length
                    );

                    long startTime = System.nanoTime();

                    long comparisons =
                            ShellSort.sortAscending(working);

                    long endTime = System.nanoTime();

                    totalTime += endTime - startTime;
                    totalComparisons += comparisons;

                    if (!isAscending(working)) {
                        throw new IllegalStateException(
                                "Hasil Shell Sort tidak ascending."
                        );
                    }
                }

                long averageTime = totalTime / REPEATS;

                long averageComparisons =
                        totalComparisons / REPEATS;

                System.out.println(
                        "Shell Sort," + size + "," + condition
                                + "," + averageTime
                                + "," + averageComparisons
                );
            }
        }
    }

    private static boolean isAscending(int[] data) {

        for (int i = 1; i < data.length; i++) {

            if (data[i - 1] > data[i]) {
                return false;
            }
        }

        return true;
    }
}
