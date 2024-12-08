package fileManagement.entity;

import java.nio.file.Path;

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

    public String getContent() {
        return content;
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

    public String getPasswordHash() {
        return passwordHash;
    }

    @Override
    public String toString() {
        return "FileEntity [fileName=" + fileName + ", owner=" + owner + ", content=" + content + "]";
    }
}
