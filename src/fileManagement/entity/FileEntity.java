package fileManagement.entity;

import fileManagement.FileService;

import java.nio.file.Path;
import java.util.Objects;

public class FileEntity {
    private Path fileName;
    private String owner;
    private String content;
    private String passwordHash;


    public FileEntity(Path fileName, String owner, String content, String passwordHash) {
        this.fileName = fileName;
        this.owner = owner;
        this.content = content;
        this.passwordHash = passwordHash;
    }

    public Path getFileName() {
        return fileName;
    }

    public void setFileName(Path fileName) {
        this.fileName = fileName;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FileEntity that)) return false;
        return Objects.equals(fileName, that.fileName) && Objects.equals(owner, that.owner) && Objects.equals(content, that.content) && Objects.equals(passwordHash, that.passwordHash);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fileName, owner, content, passwordHash);
    }

    @Override
    public String toString() {
        return "FileEntity [fileName=" + fileName + ", owner=" + owner + ", content=" + content + "]";
    }
}
