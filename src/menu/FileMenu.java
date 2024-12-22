package menu;

public class FileMenu implements Menu {
    @Override
    public void display() {
        System.out.println("""
                Команды:
                1) /createNew - Создать файл
                2) /read - Прочитать файл
                3) /delete - Удалить файл
                4) /lock - Зашифровать файл и настроить права доступа
                5) /unlock - Снять защиту с файла
                6) /edit - Изменить файл
                """);
    }

    @Override
    public <Response, Request> Response handle(Request request) {
        return null;
    }
}
