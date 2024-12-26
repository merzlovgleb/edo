package menu;

import menu.handlers.Handler;

public interface Menu {
    void display();

    <Response> Response handle(int request);
}
