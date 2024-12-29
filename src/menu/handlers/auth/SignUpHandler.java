package menu.handlers.auth;

import collections.ArrayList;
import database.Db;
import entities.Role;
import entities.User;
import menu.handlers.Handler;
import utils.Utils;

import java.io.IOException;
import java.util.UUID;

public class SignUpHandler implements Handler {
    @Override
    public User handle() {
        System.out.println("Введите свое фио");

        String fullName;
        try {
            fullName = Utils.br.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Введите свой возраст");

        int age;
        try {
            age = Integer.parseInt(Utils.br.readLine());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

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

        System.out.println("Выберите вашу роль");

        Role[] allRoles = Role.values();

        for (int i = 0; i < allRoles.length; i++) {
            System.out.println(i + ")" + allRoles[i]);
        }

        /*for (Role role : Role.values()) {
            System.out.println(role);
        }*/

        Role chosedRole;

        try {
            int roleIndex = Integer.parseInt(Utils.br.readLine());
            chosedRole = allRoles[roleIndex];
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        String userId = UUID.randomUUID().toString();

        //TODO: добавить проверку на существование такого пользователя (В ДЗ)
        User newUser = new User(userId, new ArrayList<>(), fullName, age, chosedRole, login, password);

        Db.users.add(newUser);

        return newUser;
    }
}
