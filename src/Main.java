import collections.ArrayList;
import fileManagement.entity.FileEntity;

import java.io.File;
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

    public static void main(String[] args) {
     /*   User firstUser = new User(1, "Михаил Терентьев", "materentev", "qwerty", "rab it centre", 21);
        User secondUser = new User(1, "Михаил Терентьев", "materentev", "qwerty", "rab it centre", 21);
        User thirdUser = new User(2, "Алексей Киреев", "alexeykireev", "qwerty", "itpark, pivo, sex v popu, boss, Тайланд", 31);
        System.out.println("First toString: " + firstUser);
        System.out.println("Second toString: " + secondUser);
        System.out.println("Third toString: " + thirdUser);

        System.out.println("First equals second: " + firstUser.equals(secondUser));
        System.out.println("First equals third: " + firstUser.equals(thirdUser));

        User user2 = new User(1, "dsada", "dsadas", "dsaddas", "dsadas", 48);
        user2.setId(100);

        System.out.println(user2.getId());*/

        /*User user = new User("Мария Булакина", 48);

        System.out.println(user.hashCode());
        System.out.println(user2.hashCode());*/
//        452B3A41

//        System.out.println(DemoStatic.chislo);
      /*  DemoStatic object1 = new DemoStaticChild();
        DemoStatic object2 = new DemoStaticChild();

        System.out.println("поле число которые мы достаем через объекты до изменения");
        System.out.println(object1.chislo);
        System.out.println(object2.chislo);
        object1.changeChislo(15);
        System.out.println("поле число которые мы достаем через объекты после изменения");
        System.out.println(object1.chislo);
        System.out.println(object2.chislo);

        int a = 5;
        int b = 7;
        String s1 = "s1";
        s1 += "hello";
        String s2 = "s1";

//        a == b
        s1.equals(s2);*/

        Path pathToFolderUploads = Path.of("uploads");
        if (!Files.exists(pathToFolderUploads)) {
            new File("uploads").mkdir();
        }

        Path path = Path.of("uploads", "text.cs");

        Path somePath = Path.of("src");

        if (Files.isDirectory(somePath)) {
            System.out.println(somePath.getName(0) + " директория");
        }

        try {
            if (!Files.exists(path)) {
                Files.createFile(path);
            }
        } catch (IOException e) {
            System.out.println("произошла ошибка при работе с файлом");
            throw new RuntimeException(e);
        }

        walkThroughDirectory(somePath, 0);

        ArrayList list = new ArrayList(2);
        var file = new FileEntity(Path.of("dd"), "TO DELETE", "dsadsa", "dsadas");

        list.add(file);

        list.add(new FileEntity(Path.of("dd"), "dsda", "dsadsa", "dsadas"));
        System.out.println(list);
        list.add(new FileEntity(Path.of("dd"), "dsda", "dsadsa", "dsadas"));
        System.out.println(list);
        list.add(new FileEntity(Path.of("dd"), "dsda", "dsadsa", "dsadas"));
        list.add(new FileEntity(Path.of("dd"), "dsda", "dsadsa", "dsadas"));

        System.out.println("Массив перед удалением: " + list);
        list.remove(file);
        System.out.println("Массив после удалением: " + list);
//        MAC/LINUX /Users/ivanberezuckij/work/it-park/lessons/edo;
//        WINDA: C:\Users\ivanberezuckij\work\it-park\lessons\edo;
    }
}