package web_group;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    private static final String PATTERN = "roygbv";

    public static void main(String[] args) throws IOException {
        String input = readInput("C:\\Users\\Skynet 2\\Downloads\\pv2026-main\\nikita\\aoc\\blank\\src\\main\\java\\web_group\\input.txt");
        System.out.println(solve1(input));
        System.out.println(solve2(input));
    }

    public static long solve1(String input) {
        long totalDistance = 0;
        int currentPos = 0;

        for (char color : input.toCharArray()) {
            int targetPos = PATTERN.indexOf(color);
            if (targetPos == -1) {
                continue;
            }

            int step = targetPos - currentPos;
            if (step <= 0) {
                step += 6;
            }

            totalDistance += step;
            currentPos = targetPos;
        }

        return totalDistance;
    }

    public static long solve2(String input) {
        int[] counts = new int[6];
        int totalChars = 0;

        for (char color : input.toCharArray()) {
            int idx = PATTERN.indexOf(color);
            if (idx != -1) {
                counts[idx]++;
                totalChars++;
            }
        }

        long totalDistance = 0;
        int currentPos = 0;

        for (int i = 0; i < totalChars; i++) {
            int bestStep = -1;
            int bestTarget = -1;

            for (int targetPos = 0; targetPos < 6; targetPos++) {
                if (counts[targetPos] > 0) {
                    int step = targetPos - currentPos;
                    if (step <= 0) {
                        step += 6;
                    }
                    if (step > bestStep) {
                        bestStep = step;
                        bestTarget = targetPos;
                    }
                }
            }

            counts[bestTarget]--;
            totalDistance += bestStep;
            currentPos = bestTarget;
        }

        return totalDistance;
    }

    private static String readInput(String filePath) throws IOException {
        return Files.readString(Path.of(filePath)).trim();
    }
}
