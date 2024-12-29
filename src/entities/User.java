package entities;

import collections.ArrayList;
import fileManagement.entity.FileEntity;

import java.io.FileNotFoundException;
import java.io.Serializable;
import java.nio.file.Path;
import java.util.Objects;


public class User implements Serializable {
    private String userId;
    private ArrayList<FileEntity> files;
    private String fullName;
    private int age;
    private Role role;
    private String login;
    private String password;

    private static final long serialVersionUID = 12214343L;


    public User(String userId, ArrayList<FileEntity> files, String fullName, int age, Role role, String login, String password) {
        this.userId = userId;
        this.files = files;
        this.fullName = fullName;
        this.age = age;
        this.role = role;
        this.login = login;
        this.password = password;
    }

    public void setFiles(ArrayList<FileEntity> files) {
        this.files = files;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    private FileEntity getFileByName(String fileName) {
        for (int i = 0; i < files.getSize(); i++) {
            FileEntity file = files.get(i);
            Path filePath = file.getFileName();
            String fileToString = filePath.toString();
            if (fileToString.equals(fileName) && hasAccess(file)) {
                return file;
            }
        }
        throw new IllegalArgumentException("You don't have access to the file");
    }

    private boolean hasAccess(FileEntity file) {
        return file.getOwner() != null && file.getOwner().getUserId().equals(this.userId);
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

    public ArrayList<FileEntity> getFiles() {
        return files;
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

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", files=" + files +
                ", fullName='" + fullName + '\'' +
                ", age=" + age +
                ", role=" + role +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
