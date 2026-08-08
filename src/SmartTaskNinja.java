import view.CliMenu;

/**
 * 
 * SmartTask
 * 
 * <p> La clase principal del programa SmartTask NINJA.
 * Crea una instancia de la clase Climenu y la inicia con su método start.
 * Creando así la interacción con el usuario a través de la línea de comandos.
 */
public class SmartTaskNinja {
    public static void main(String[] args) throws Exception {
        CliMenu menu = new CliMenu();
        menu.start();
    }
}
