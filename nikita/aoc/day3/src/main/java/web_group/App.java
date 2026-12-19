package web_group;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {
    public static void main(String[] args) throws IOException {
        List<String> grid = readInput("C:\\Users\\Skynet 2\\Downloads\\pv2026-main\\nikita\\aoc\\day3\\src\\main\\java\\web_group\\input.txt");
        System.out.println(solve1(grid));
    }

    public static long solve1(List<String> grid) {
        int rows = grid.size();
        if (rows == 0) return 0;
        int cols = grid.get(0).length();

        long count = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid.get(r).charAt(c) != '#') {
                    continue;
                }


                int maxSide = Math.min(rows - 1 - r, cols - 1 - c);

                for (int d = 1; d <= maxSide; d++) {
                    if (grid.get(r).charAt(c + d) == '#' &&
                        grid.get(r + d).charAt(c) == '#' &&
                        grid.get(r + d).charAt(c + d) == '#') {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    private static List<String> readInput(String filePath) throws IOException {
        return Files.readAllLines(Path.of(filePath)).stream()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .toList();
    }
}
