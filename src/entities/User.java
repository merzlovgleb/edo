package entities;

import collections.ArrayList;
import fileManagement.entity.FileEntity;

import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.util.Objects;


public class User {
    private String userId;
    private ArrayList files;
    private String fullName;
    private int age;
    private Role role;

    public User(String userId, ArrayList files, String fullName, int age, Role role) {
        this.userId = userId;
        this.files = files;
        this.fullName = fullName;
        this.age = age;
        this.role = role;
    }

    void addFile(FileEntity file) {
        files.add(file);
    }

    String viewFile(String fileName) throws FileNotFoundException {
        FileEntity file = getFileByName(fileName);
        return file.getContent();
    }

    void editFile(String fileName, String newContent) throws FileNotFoundException {
        FileEntity file = getFileByName(fileName);
        file.setContent(newContent);
    }

    void deleteFile(String fileName) throws FileNotFoundException {
        FileEntity file = getFileByName(fileName);
        files.remove(file);
    }


    private FileEntity getFileByName(String fileName) throws FileNotFoundException {
        for (int i = 0; i < files.getSize(); i++) {
            FileEntity file = files.get(i);
            Path filePath = file.getFileName();
            String fileToString = filePath.toString();
            if (fileToString.equals(fileName)) {
                return file;
            }
        }
        throw new FileNotFoundException("File not found");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return age == user.age && Objects.equals(userId, user.userId) && Objects.equals(files, user.files) && Objects.equals(fullName, user.fullName) && role == user.role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, files, fullName, age, role);
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public ArrayList getFiles() {
        return files;
    }

    public void setFiles(ArrayList files) {
        this.files = files;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
