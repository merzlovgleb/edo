package menu;

import collections.ArrayList;
import menu.handlers.Handler;
import menu.handlers.auth.AuthHandler;
import menu.handlers.auth.SignUpHandler;

public class AuthMenu implements Menu {
    private ArrayList<Handler> handlers = new ArrayList<>() {{
        add(new AuthHandler());
        add(new SignUpHandler());
    }};

    @Override
    public void display() {
        System.out.println("""
                Welcome to the club body.
                Здесь ты можешь хранить различные файлы безопасны (даже интимные 🤭🤭🤭🤭)
                Команды:
                1) /auth - авторизоваться
                2) /signup - зарегистрироваться
                """);
    }

    @Override
    public Object handle(int request) {
        return handlers.get(request - 1).handle();
    }
}
