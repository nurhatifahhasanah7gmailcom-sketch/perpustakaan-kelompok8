
public class ShellSort {

    // Shell Sort ascending
    public static long sortAscending(int[] data) {
        long comparisons = 0;

        for (int gap = data.length / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < data.length; i++) {
                int temp = data[i];
                int j = i;

                while (j >= gap) {
                    comparisons++;

                    if (data[j - gap] > temp) {
                        data[j] = data[j - gap];
                        j -= gap;
                    } else {
                        break;
                    }
                }

                data[j] = temp;
            }
        }

        return comparisons;
    }

    // Shell Sort descending
    public static long sortDescending(int[] data) {
        long comparisons = 0;

        for (int gap = data.length / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < data.length; i++) {
                int temp = data[i];
                int j = i;

                while (j >= gap) {
                    comparisons++;

                    if (data[j - gap] < temp) {
                        data[j] = data[j - gap];
                        j -= gap;
                    } else {
                        break;
                    }
                }

                data[j] = temp;
            }
        }

        return comparisons;
    }
}
