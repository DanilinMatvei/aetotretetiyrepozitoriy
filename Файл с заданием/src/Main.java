import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        compare(1);
        compare(2);
        compare(5);
        compare(15);
    }

    public static void compare(int day) {
        System.out.println("=== Day " + day + " ===");
        int[] startNumbers = { 21, 1, 20, 23 };
        int iterative = chooseHobbyIterative(startNumbers, day);
        int recursive = chooseHobbyRecursive(startNumbers, day, new int[day]);
        System.out.println("Iterative = " + iterative + " | Recursive = " + recursive);
        System.out.println();
    }

    public static int chooseHobbyRecursive(int[] startNumbers, int day, int[] memory) {
        // Если результат уже посчитан — переиспользуем (динамическое программирование)
        if (memory[day - 1] != 0) {
            return memory[day - 1];
        }

        // Печать только для реально новых вызовов — после проверки memory
        System.out.println(">>> " + day);

        // Предыдущее значение
        int prev;
        if (day == 1) {
            prev = startNumbers[3]; // позиция 3 = "вторая половина года"
        } else {
            prev = chooseHobbyRecursive(startNumbers, day - 1, memory);
        }

        // Пре-пре-предыдущее значение
        int prePrePrev;
        if (day < 4) {
            prePrePrev = startNumbers[day]; // day=1→[1], 2→[2], 3→[3]
        } else {
            prePrePrev = chooseHobbyRecursive(startNumbers, day - 3, memory);
        }

        int result = (prev * prePrePrev) % 10 + 1;
        memory[day - 1] = result; // запоминаем перед возвратом
        return result;
    }

    public static int chooseHobbyIterative(int[] startNumbers, int day) {
        List<Integer> numbers = new ArrayList<>();

        numbers.add(startNumbers[0]);
        numbers.add(startNumbers[1]);
        numbers.add(startNumbers[2]);
        numbers.add(startNumbers[3]);

        for (int d = 0; d < day; d++) {
            int index = d + 4;
            int prev = numbers.get(index - 1);
            int prePrePrev = numbers.get(index - 3);
            numbers.add((prev * prePrePrev) % 10 + 1);
        }

        return numbers.get(numbers.size() - 1);
    }
}