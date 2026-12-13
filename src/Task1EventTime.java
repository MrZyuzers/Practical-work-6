import java.util.Scanner;

public class Task1EventTime {
    public static void main(String[] args) {
        // читаем весь ввод и убираем скобки и запятые
        Scanner scanner = new Scanner(System.in);
        String input = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
        String[] tokens = input.replaceAll("[\\[\\],]", " ").trim().split("\\s+");

        int n = tokens.length;
        if (tokens.length == 1 && tokens[0].isEmpty()) {
            n = 0;
        }

        long[] array = new long[n];
        for (int i = 0; i < n; i++) {
            array[i] = Long.parseLong(tokens[i]);
        }

        radixSort(array);

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(array[i]);
        }
        System.out.println();
    }

    // поразрядная сортировка: сортируем по цифрам, начиная с младшего разряда
    // подходит, потому что число десятичных разрядов ограничено
    static void radixSort(long[] array) {
        if (array.length == 0) {
            return;
        }

        // ищем максимум, чтобы знать сколько разрядов обрабатывать
        long max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }

        long[] temp = new long[array.length];
        int[] count = new int[10];

        // один проход на каждый разряд: единицы, десятки, сотни и т.д.
        for (long digit = 1; max / digit > 0; digit *= 10) {
            // считаем сколько чисел имеет каждую цифру в текущем разряде
            for (int d = 0; d < 10; d++) {
                count[d] = 0;
            }
            for (int i = 0; i < array.length; i++) {
                int d = (int) ((array[i] / digit) % 10);
                count[d]++;
            }

            // превращаем количества в позиции
            for (int d = 1; d < 10; d++) {
                count[d] += count[d - 1];
            }

            // раскладываем числа по позициям, идем с конца чтобы порядок не ломался
            for (int i = array.length - 1; i >= 0; i--) {
                int d = (int) ((array[i] / digit) % 10);
                count[d]--;
                temp[count[d]] = array[i];
            }

            // переписываем обратно
            for (int i = 0; i < array.length; i++) {
                array[i] = temp[i];
            }
        }
    }
}
