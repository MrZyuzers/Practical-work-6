import java.util.Scanner;

public class Task3Pixels {
    public static void main(String[] args) {
        // читаем весь ввод и убираем скобки и запятые
        Scanner scanner = new Scanner(System.in);
        String input = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
        String[] tokens = input.replaceAll("[\\[\\],]", " ").trim().split("\\s+");

        int n = tokens.length;
        if (tokens.length == 1 && tokens[0].isEmpty()) {
            n = 0;
        }

        double[] array = new double[n];
        for (int i = 0; i < n; i++) {
            array[i] = Double.parseDouble(tokens[i]);
        }

        bucketSort(array);

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(array[i]);
        }
        System.out.println();
    }

    // блочная сортировка: координаты лежат в [0, 1), поэтому раскладываем
    // их по 10 соседним диапазонам [0.0, 0.1), [0.1, 0.2), ... [0.9, 1.0)
    static void bucketSort(double[] array) {
        int n = array.length;
        if (n == 0) {
            return;
        }

        double[][] buckets = new double[10][n];
        int[] sizes = new int[10];

        // раскладываем по блокам: первая цифра после точки - номер блока
        for (int i = 0; i < n; i++) {
            int b = (int) (array[i] * 10);
            if (b > 9) {
                b = 9; // на случай значения 1.0
            }
            buckets[b][sizes[b]] = array[i];
            sizes[b]++;
        }

        // сортируем каждый блок вставками и выписываем подряд
        int pos = 0;
        for (int b = 0; b < 10; b++) {
            insertionSort(buckets[b], sizes[b]);
            for (int i = 0; i < sizes[b]; i++) {
                array[pos] = buckets[b][i];
                pos++;
            }
        }
    }

    // обычная сортировка вставками для маленького блока
    static void insertionSort(double[] bucket, int size) {
        for (int i = 1; i < size; i++) {
            double value = bucket[i];
            int j = i - 1;
            // сдвигаем все большие элементы вправо
            while (j >= 0 && bucket[j] > value) {
                bucket[j + 1] = bucket[j];
                j--;
            }
            bucket[j + 1] = value;
        }
    }
}
