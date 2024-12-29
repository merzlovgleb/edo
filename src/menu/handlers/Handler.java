package menu.handlers;

import java.io.Serializable;

public interface Handler extends Serializable {
    Object handle();
}
