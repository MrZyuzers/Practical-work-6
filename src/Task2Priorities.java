import java.util.Scanner;

public class Task2Priorities {
    public static void main(String[] args) {
        // читаем весь ввод и убираем скобки и запятые
        Scanner scanner = new Scanner(System.in);
        String input = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
        String[] tokens = input.replaceAll("[\\[\\],]", " ").trim().split("\\s+");

        int n = tokens.length;
        if (tokens.length == 1 && tokens[0].isEmpty()) {
            n = 0;
        }

        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = Integer.parseInt(tokens[i]);
        }

        int[] sorted = countingSort(array);

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(sorted[i]);
        }
        System.out.println();
    }

    // сортировка подсчетом: приоритетов всего 5, поэтому просто считаем каждый
    // важно: сортировка устойчивая, заявки с одинаковым приоритетом
    // остаются в исходном порядке
    static int[] countingSort(int[] array) {
        int[] count = new int[6]; // индексы 1..5, нулевой не используем

        // считаем сколько заявок каждого приоритета
        for (int i = 0; i < array.length; i++) {
            count[array[i]]++;
        }

        // превращаем количества в конечные позиции:
        // count[p] - сколько заявок с приоритетом <= p
        for (int p = 2; p <= 5; p++) {
            count[p] += count[p - 1];
        }

        // раскладываем заявки, идем с конца - так порядок внутри
        // одного приоритета сохраняется
        int[] result = new int[array.length];
        for (int i = array.length - 1; i >= 0; i--) {
            int priority = array[i];
            count[priority]--;
            result[count[priority]] = array[i];
        }

        return result;
    }
}
