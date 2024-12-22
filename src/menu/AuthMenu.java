package menu;

public class AuthMenu implements Menu {
    @Override
    public void display() {
        System.out.println("""
                Welcome to the club body.
                Здесь ты можешь хранить различные файлы безопасны (даже интимные 🤭🤭🤭🤭)
                Команды:
                1) /auth - авторизоваться
                2) /signup - зарегистрироваться
                3) /file Перейти к управлению файлами
                4) /user Перейти к управлению пользователем 
                """);
    }

    @Override
    public <Response, Request> Response handle(Request request) {
        return null;
    }
}
