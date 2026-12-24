import java.nio.file.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        String file = "links.txt";
        if (args.length > 0) file = args[0];
        Scanner sc = new Scanner(Path.of(file));
        // в каждой строке ссылка и имя файла через пробел
        while (sc.hasNextLine()) {
            String[] pair = Download.parse(sc.nextLine());
            if (pair.length == 2) {
                try {
                    Download.save(pair[0], Path.of(pair[1]));
                } catch (Exception e) {
                    System.out.println("ошибка: " + e.getMessage());
                }
            }
        }
        sc.close();
    }
}
