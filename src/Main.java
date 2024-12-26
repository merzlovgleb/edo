import collections.ArrayList;
import menu.AuthMenu;
import menu.FileMenu;
import menu.Menu;
import menu.UserMenu;
import utils.Utils;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void walkThroughDirectory(Path pathToDirectory, int level) {

        try (DirectoryStream<Path> filesIntoSrc = Files.newDirectoryStream(pathToDirectory)) {
            for (Path file : filesIntoSrc) {
                String indent = " ".repeat(level * 10);
                if (Files.isDirectory(file)) {
                    System.out.println(indent + "[Директория] " + file.getFileName());
                    walkThroughDirectory(file, level + 1); // Рекурсивный вызов с увеличением уровня
                } else {
                    System.out.println(indent + "[Файл] " + file.getFileName());
                }
            }
        } catch (Exception exception) {
            System.err.println("Ошибка при обработке директории: " + pathToDirectory);
            exception.printStackTrace();
        }

//        File.separator
//        "\\"
    }

    public static void main(String[] args) throws IOException {
        ArrayList<Menu> menus = new ArrayList<>() {{
            add(new AuthMenu());
            add(new FileMenu());
            add(new UserMenu());
        }};

        AuthMenu menu = (AuthMenu) menus.get(0);
        menu.display();

        int command = Integer.valueOf(Utils.br.readLine());
        menu.handle(command);
    }
}