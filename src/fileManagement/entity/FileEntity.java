package fileManagement.entity;

import entities.User;

import java.io.Serializable;
import java.nio.file.Path;
import java.util.Objects;

public class FileEntity implements Serializable {
    private Path fileName;
    private User owner;
    private String content;
    private String passwordHash;

    private static final long serialVersionUID = 19912343L;

    public FileEntity(Path fileName, User owner, String content, String passwordHash) {
        this.fileName = fileName;
        this.owner = owner;
        this.content = content;
        this.passwordHash = passwordHash;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public Path getFileName() {
        return fileName;
    }

    public void setFileName(Path fileName) {
        this.fileName = fileName;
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
