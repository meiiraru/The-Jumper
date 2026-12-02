package mlgame;

import cinnamon.Cinnamon;
import cinnamon.Client;
import cinnamon.events.Events;
import mlgame.gui.MainMenu;
import org.lwjgl.glfw.GLFW;

public class Main {

    private final static int w = 225;
    private final static int h = 400;
    private static float s = 2f;

    public static void main(String... args) {
        Client.mainScreen = MainMenu::new;
        Cinnamon.NAMESPACE = "mlgame";
        Cinnamon.TITLE = "The Jumper";
        Cinnamon.WIDTH = (int) (w * s);
        Cinnamon.HEIGHT = (int) (h * s);
        Client client = Client.getInstance();
        Events.WINDOW_RESIZE.register("mlgame:window_resize", (w, h) -> {
            client.window.setResizable(false);
            client.window.updateSize((int) (w * s), (int) (h * s), s, true);
        });
        Events.KEY_PRESS.register("mlgame:key_press", (key, scancode, action, mods) -> {
            //key, scancode, action, mods
            if ((int) action == GLFW.GLFW_PRESS) {
                switch ((int) key) {
                    case GLFW.GLFW_KEY_MINUS, GLFW.GLFW_KEY_KP_SUBTRACT -> {
                        s = Math.max(1f, s - 1f);
                        client.window.setSize((int) (w * s), (int) (h * s));
                    }
                    case GLFW.GLFW_KEY_EQUAL, GLFW.GLFW_KEY_KP_ADD -> {
                        s++;
                        client.window.setSize((int) (w * s), (int) (h * s));
                    }
                }
            }
        });
        new Cinnamon(args).run();
    }
}
