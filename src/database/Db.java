package database;

import collections.ArrayList;
import entities.User;
import fileManagement.FileService;

import java.io.IOException;
import java.io.Serializable;

public class Db implements Serializable {
    public static ArrayList<User> users = new ArrayList<>();

    private static final long serialVersionUID = 1321312L;

    public static void serialize() {
        FileService fileService = new FileService();

        try {
            fileService.serialize(users);
        } catch (IOException exception) {
            System.err.println("Произошла ошибка при сериализации: " + exception.getMessage());
        }
    }

    public static void deserialize() {
        FileService fileService = new FileService();
        try {
            users = fileService.deserialize();
        } catch (Exception e) {
            System.err.println("Произошла ошибка при десериализации: " + e.getMessage());
        }
    }
}
