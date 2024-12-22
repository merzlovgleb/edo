package menu;

public class UserMenu implements Menu {
    @Override
    public void display() {
        System.out.println("""
                Команды:
                1) /settings Поменять настройки
                2) /viewFiles - посмотреть все файлы
                3) /viewFile - посмотреть файл
                """);
    }

    @Override
    public <Response, Request> Response handle(Request request) {
        return null;
    }
}
