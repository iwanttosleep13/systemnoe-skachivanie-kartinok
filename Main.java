import java.io.IOException;
import java.nio.file.*;
import java.util.Scanner;
import java.io.*;
import java.net.URI;
import java.net.URLConnection;

public class Main {
    static void download(Scanner sc) {
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) break;
            if (line.isEmpty()) continue;
            String[] pair = Download.parse(line);
            if (pair.length != 2) {
                System.out.println("укажи ссылку и имя файла");
                continue;
            }
            try {
                Download.save(pair[0], Path.of(pair[1]));
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("ошибка скачивания: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        // можно читать с клавиатуры или из файла
        if (args.length == 0) {
            System.out.println("введи ссылку и имя файла через пробел, exit - выход");
            Scanner sc = new Scanner(System.in);
            download(sc);
            sc.close();
        } else {
            try (Scanner sc = new Scanner(Path.of(args[0]))) {
                download(sc);
            } catch (IOException e) {
                System.out.println("не удалось открыть файл со ссылками");
            }
        }
        System.out.println("работа закончена");
    }
}

class Download {
    static void save(String address, Path file) throws IOException {
        URLConnection connection = URI.create(address).toURL().openConnection();
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(30000);
        Files.createDirectories(file.toAbsolutePath().getParent());
        try (InputStream in = connection.getInputStream()) {
            Files.copy(in, file, StandardCopyOption.REPLACE_EXISTING);
        }
        System.out.println("скачан файл: " + file);
    }

    static String[] parse(String line) {
        return line.trim().split("\\s+", 2);
    }
}
