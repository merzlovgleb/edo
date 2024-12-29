package fileManagement;

import collections.ArrayList;
import entities.Role;
import entities.User;
import fileManagement.entity.FileEntity;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

// класс, описывающий use-case из нашей схемы
public class FileService {
    private String baseFilesPath = "uploads";
    private String serializePath = "data.ser";
    private ArrayList fileList = new ArrayList();

    /*public void createDirectory() {
        Path pathToFolderUploads = Path.of(baseFilesPath);
        if (!Files.exists(pathToFolderUploads) ) {
            new File(baseFilesPath).mkdir();
        }
    }*/

    public void serialize(ArrayList<User> users) throws IOException {
        createDirectory();

        Path pathToSerializeFile = Path.of(baseFilesPath, serializePath);

        FileOutputStream fileOutputStream = new FileOutputStream(
                pathToSerializeFile.toFile()
        );

        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

        objectOutputStream.writeObject(users);
    }

    public ArrayList<User> deserialize() throws IOException, ClassNotFoundException {
        Path pathToSerializeFile = Path.of(baseFilesPath, serializePath);

        FileInputStream fileInputStream = new FileInputStream(
                pathToSerializeFile.toFile()
        );

        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

        ArrayList<User> users = (ArrayList<User>) objectInputStream.readObject();
        return users;
    }

    public void createDirectory() {
        Path pathToFolderUploads = Path.of(baseFilesPath);

        if (isDirectoryExists(pathToFolderUploads)) return;

        new File(baseFilesPath).mkdir();
    }

    private boolean isDirectoryExists(Path pathToDirectory) {
        return Files.exists(pathToDirectory);
    }

    public void createFile(String fileName, String owner, String content, String password) {
        createDirectory();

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

        FileEntity savedFile = new FileEntity(
                pathToFile.getFileName(),
                new User(
                        "dsadasdas",
                        new ArrayList<>(),
                        "dasdas",
                        2,
                        Role.User,
                        null,
                        null
                ),
                content,
                password
        );
        fileList.add(savedFile);
    }
}
