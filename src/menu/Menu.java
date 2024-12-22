package menu;

public interface Menu {
    void display();

    <Response, Request> Response handle(Request request);
}
