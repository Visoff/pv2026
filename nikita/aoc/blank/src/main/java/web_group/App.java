package web_group;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class App {
    public static void main(String[] args) throws FileNotFoundException {
        List<Long> input = readInput("C:/Users/Skynet 2/Downloads/pv2026-main/tasks/aoc/blank/input.txt");
        System.out.println("Часть 1: " + solve1(input));
        System.out.println("Часть 2: " + solve2(input));
    }

    public static long solve1(List<Long> input) {
        Map<Long, Integer> counts = new HashMap<>();
        for (long id : input) {
            counts.put(id, counts.getOrDefault(id, 0) + 1);
        }

        List<Map.Entry<Long, Integer>> sorted = new ArrayList<>(counts.entrySet());
        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        return sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();
    }

    public static long solve2(List<Long> input) {
        Map<Long, Integer> counts = new HashMap<>();
        for (long id : input) {
            counts.put(id, counts.getOrDefault(id, 0) + 1);
        }

        List<Map.Entry<Long, Integer>> sorted = new ArrayList<>(counts.entrySet());
        // Единственное отличие: сортируем по возрастанию (a сравниваем с b, а не наоборот)
        sorted.sort((a, b) -> a.getValue().compareTo(b.getValue()));

        return sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();
    }

    private static List<Long> readInput(String filePath) throws FileNotFoundException {
        List<Long> numbers = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLong()) {
                numbers.add(scanner.nextLong());
            }
        }
        return numbers;
    }
}
