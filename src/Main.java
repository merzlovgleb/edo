import fileManagement.FileService;

public class Main {
    public static void main(String[] args) {
        FileService fileService = new FileService();

        fileService.createFile("text.txt", "Ivan", "миша топ", "qwerty");
    }
}