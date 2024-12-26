package menu.handlers.auth;

import database.Db;
import entities.User;
import menu.handlers.Handler;
import utils.Utils;

import java.io.IOException;

public class AuthHandler implements Handler {
    @Override
    public User handle() {
        System.out.println("Введи свой логин");
        String login;
        try {
            login = Utils.br.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Введите пароль");
        String password;
        try {
            password = Utils.br.readLine();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        var users = Db.users;
        for (int i = 0; i < users.getSize(); i++) {
            var user = users.get(i);

            if (
                    user.getLogin().equals(login)
                            && user.getPassword().equals(password)
            ) {
                return user;
            }
        }

        throw new IllegalArgumentException("Такого пользователя нет");
    }
}
