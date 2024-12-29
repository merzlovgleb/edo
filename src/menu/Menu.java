package menu;

import menu.handlers.Handler;

import java.io.Serializable;

public interface Menu extends Serializable {
    void display();

    static final long serialVersionUID = 13434343L;

    <Response> Response handle(int request);
}
