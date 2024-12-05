package fileManagement;

import fileManagement.entity.FileEntity;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

// класс, описывающий use-case из нашей схемы
public class FileService {
    private String baseFilesPath = "uploads";

    public void createFile(String fileName, String owner, String content, String password) {
        Path pathToFile = Path.of(baseFilesPath, fileName);

        Path createdFile = null;
        try {
            createdFile = Files.createFile(pathToFile);
        } catch (IOException exception) {
            System.out.println("Произошла ошибка при создании файла: " + exception.getMessage());
            throw new IllegalArgumentException("Некорректный путь при создании файла");
        }

        File file = createdFile.toFile();

        try (
                OutputStreamWriter writer = new OutputStreamWriter(
                        new FileOutputStream(file)
                )
        ) {
            writer.write(content);
        } catch (IOException e) {
            System.out.println("Произошла ошибка при записи контента в файл: " + e.getMessage());
        }

        FileEntity savedFile = new FileEntity(pathToFile.getFileName(), owner, content, password);

    }
}
