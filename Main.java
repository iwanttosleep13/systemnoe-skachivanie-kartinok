import java.nio.file.*;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Path list = Path.of(args.length == 0 ? "links.txt" : args[0]);
        // в каждой строке ссылка, затем путь для сохранения
        List<String> lines = Files.readAllLines(list);
        for (String line : lines) {
            if (line.isBlank()) continue;
            try {
                String[] pair = Download.parse(line);
                Download.save(pair[0], Path.of(pair[1]));
            } catch (Exception e) {
                System.out.println("ошибка скачивания: " + e.getMessage());
            }
        }
    }
}
