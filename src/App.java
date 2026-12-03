import Model.menu;

public class App {
    public static void main(String[] args) {
        menu menuPrincipal = new menu();
        try {
            menuPrincipal.Menu();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
