package http;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Укажите путь к файлу с запросом, например:");
            System.out.println("  requests/hello.txt");
            return;
        }

        String raw = Files.readString(Path.of(args[0]), StandardCharsets.UTF_8);
        Request request = RequestParser.parse(raw);
        System.out.println(request);
    }
}
