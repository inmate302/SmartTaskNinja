
package view;

import java.util.List;
import java.util.Scanner;
import model.Task;
import service.TaskManager;

/**
 * Menú de línea de comandos (CliMenu)
 * 
 *<p> La responsabilidad de esta clase es llamar los distintos métodos
 +para agregar, contar y eliminar tareas como también marcarlas como completadas
 +e imprimir toda esa información en pantalla. </p>
 */
public class CliMenu {
    
    TaskManager tasks = new TaskManager();
    //int taskAmount;
    int pending;
    int complete;
    int all;

    
    private int filterCounter = 1;
    private Scanner input;
    private boolean exit = false;

    private String logo = """                                            
            ░█▀▀░█▄█░█▀█░█▀▄░▀█▀░░░▀█▀░█▀█░█▀▀░█░█░░░█▀█░▀█▀░█▀█░▀▀█░█▀█ ▄███▄   
            ░▀▀█░█░█░█▀█░█▀▄░░█░░░░░█░░█▀█░▀▀█░█▀▄░░░█░█░░█░░█░█░░░█░█▀█ █òLó█
            ░▀▀▀░▀░▀░▀░▀░▀░▀░░▀░░░░░▀░░▀░▀░▀▀▀░▀░▀░░░▀░▀░▀▀▀░▀░▀░▀▀░░▀░▀ ▀███▀
            """;
    /**
     * Este método da inicio a la interfaz de la línea de comandos.
     * Inicializa las variables que registrará la cantidad de tareas pendientes y completas,
     * como también la totalidad de las tareas. Además inicializa el Scanner que registrara
     * los datos ingresados por el usuario.
     * 
     * Al no existir tareas se llama al método initialSetup para que el usuario cree su primera
     * tarea. Luego la aplicación sigue su flujo imprimiendo el logo y las tareas en pantalla
     * junto con las opciones.
     * 
     */
    public void start() {
        System.out.print("\033\143");
        //taskAmount = tasks.taskCount();
        pending = tasks.listPending().size();
        complete = tasks.listComplete().size();
        all = tasks.listAll().size();
        input = new Scanner(System.in);
        if (all == 0){
            initialSetup();
        }
        while (!exit) {
            printLogo();
            System.out.println("TAREAS PENDIENTES: " + pending);
            listAllTasks();
            printMainMenu();
            String option = input.nextLine().trim();
            processOption(option);
        }
        
        input.close();
    }
    /**
     * Este método procesa la entrada del usuario para llamar
     * a los respectivos métodos que permitiran crear, eliminar y 
     * marcar tareas como completadas. Además da la opción para cerrar
     * el programa y filtrar las tareas.
     * @param option la opción ingresada por el usuario.
     */
    private void processOption(String option) {
        switch (option) {
            case "x":
                System.out.println("¡Hasta luego!");
                exit = true;
                System.out.print("\033\143");
                break;
            case "f":
                System.out.print("\033\143");                
                filterTasks();
                System.out.print("\033\143");                
                break;
            case "1":
                System.out.print("\033\143");                
                addTask();
                System.out.print("\033\143");
                break;
            case "2":
                System.out.print("\033\143");
                printLogo();
                listAllTasks();
                markTaskAsComplete();
                input.nextLine();
                System.out.print("\033\143");
                break;
            case "3":
                System.out.print("\033\143");
                printLogo();
                listAllTasks();
                deleteTask();
                input.nextLine();
                System.out.print("\033\143");
                break;
            default:
                System.out.println("Opción no reconocida. Intente de nuevo.");
                System.out.println("Presione ENTRAR para continuar");
                input.nextLine();
                System.out.print("\033\143");
                break;
        }
    }
    /**
     * Imprime en pantalla el logo de la aplicación.
     */
    private void printLogo() {
        System.out.println(logo);
        System.out.println("Herramienta de administración de tareas");
        System.out.println("");
    }

    /**
     * Imprime en pantala el menú de opciones con el que
     * interactuará el usuario.
     */
    private void printMainMenu() {
        System.out.println("");
        System.out.println("1) Agregar tarea");
        System.out.println("2) Marcar tarea como terminada");
        System.out.println("3) Eliminar tarea");
        System.out.println("");
        System.out.println("x) Salir          f) Filtrar tareas");
    }
    /**
     * Este método realiza la configuración inicial.
     * Pide al usuario ingresar su primera tarea y la crea.
     */
    private void initialSetup(){
        printLogo();
        System.out.println("No existe ninguna tarea aún.");
        System.out.println("Presiona ENTRAR para agregar tu primera tarea.");
        input.nextLine();
        System.out.print("\033\143");
        addTask();
    }
    /**
     * Este método agrega las tareas al gestor.
     * Valida y se sigue ejecutando hasta que el usuario
     * ingrese un dato válido.
     */
    private void addTask(){
        printLogo();
        String d = "";
        while (d.trim().isEmpty()) {
            System.out.println("Ingresa una descripción para la tarea:");
            System.out.println("Si excede los 21 carácteres su descripción será truncada.");
            d = input.nextLine();

            if (d.trim().isEmpty()) {
                System.out.print("\033\143");
                printLogo();
                System.out.println("Descripción de tarea no puede estar vacía.");
            }
        }
        System.out.print("\033\143");
        
        int p = -1;
        while (p < 1 || p > 3) {
            System.out.print("\033\143");
            printLogo();
            System.out.println("Ingrese un número entre 1 y 3 para la prioridad de la tarea");
            System.out.println("donde 3 es de prioridad URGENTE.");
            p = input.nextInt();
            
            if (p < 1 || p > 3) {
                System.out.print("\033\143");
                printLogo();
                System.out.println("Prioridad inválida. Debe ser un número entre 1 y 3.");
            }
        }
        
        System.out.print("\033\143");
        if (p == 3){
            tasks.addUrgentTask(d, p);  
        } else {
            tasks.addNormalTask(d, p);
        }
        input.nextLine();
        updateCounters();
    }

    /**
     * Este método pide al usuario el número identificador
     * de la tarea que desea eliminar.
     * Si no encuentra la id ingresada solicita id a usuario
     * hasta que ingrese una id existente.
     */
    private void deleteTask(){
        int id = 0;
        Task foundTask = null;
        while (foundTask == null) {
            System.out.println("Ingrese el id de la tarea que desea eliminar: ");
            id = input.nextInt();
            System.out.print("\033\143");
            foundTask = tasks.searchTaskById(id);
            if (foundTask == null){
                System.out.print("\033\143");
                printLogo();
                listAllTasks();
                System.out.println("No existe tarea con esa id. Intenta de nuevo.");
            }
        }    
        tasks.deleteTask(id);
        printLogo();
        System.out.println("Tarea " + id + " eliminada.");
        input.nextLine();
        updateCounters();
        
    }
    
    /**
     * Este método pide al usuario el número identificador
     * de la tarea que desea marcar como terminada.
     * Si no encuentra la id ingresada solicita id a usuario
     * hasta que ingrese una id existente.
     */
    private void markTaskAsComplete(){
        int id = 0;
        Task foundTask = null;
        while (foundTask == null) {
            System.out.println("Ingrese el id de la tarea que desea marcar como completada: ");
            id = input.nextInt();
            System.out.print("\033\143");
            foundTask = tasks.searchTaskById(id);
            if (foundTask == null){
                System.out.print("\033\143");
                printLogo();
                listAllTasks();
                System.out.println("No existe tarea con esa id. Intenta de nuevo.");
            }
        }
        tasks.markAsComplete(id);
        printLogo();
        System.out.println("Tarea " + id + " ha sido completada.");
        input.nextLine();
        updateCounters();
    }

    /**
     * Este método lista e imprime en pantalla todas las tareas
     * realizadas o pendientes. Crea una copia de todas las tareas
     * y las guarda en la lista sortedTasks para imprimir las tareas
     * ordenadas por id.
     */
    private void listAllTasks(){
        System.out.println("| ID |        Tarea          | Prioridad |  Tipo   | Estado |");
        System.out.println("|----|-----------------------|-----------|---------|--------|");
        List<Task> sortedTasks = tasks.listAll();
        sortedTasks.sort((t1, t2) -> Integer.compare(t1.getId(), t2.getId()));
            for (Task task : sortedTasks) {
                String formatted = String.format("| %-2d | %-21s | %-9d | %-7s | %-6s |",
                task.getId(),
                truncate(task.getDescription(), 21),
                task.getPriority(),
                task.getTaskType(),
                task.isDone() ? "  ✓  " : "  ○  ");
                System.out.println(formatted);
            }
            updateCounters(); 
    }
    
    /**
     * Este método lista e imprime en pantalla todas las tareas pendientes. 
     * Crea una copia de estas y las guarda en la lista sortedTasks para 
     * imprimir las tareas ordenadas por id.
     */
    private void listPendingTasks(){
        System.out.println("| ID |        Tarea          | Prioridad |  Tipo   | Estado |");
        System.out.println("|----|-----------------------|-----------|---------|--------|");
        List<Task> sortedTasks = tasks.listPending();
        sortedTasks.sort((t1, t2) -> Integer.compare(t1.getId(), t2.getId()));
            for (Task task : sortedTasks) {
                String formatted = String.format("| %-2d | %-21s | %-9d | %-7s | %-6s |",
                task.getId(),
                truncate(task.getDescription(), 21),
                task.getPriority(),
                task.getTaskType(),
                task.isDone() ? "  ✓  " : "  ○  ");
                System.out.println(formatted);
            }
            updateCounters(); 
    }
    /**
     * Este método lista e imprime en pantalla todas las tareas completadas. 
     * Crea una copia de estas y las guarda en la lista sortedTasks para 
     * imprimir las tareas ordenadas por id.
     */
    private void listCompleteTasks(){
        System.out.println("| ID |        Tarea          | Prioridad |  Tipo   | Estado |");
        System.out.println("|----|-----------------------|-----------|---------|--------|");
        List<Task> sortedTasks = tasks.listComplete();
        sortedTasks.sort((t1, t2) -> Integer.compare(t1.getId(), t2.getId()));
            for (Task task : sortedTasks) {
                String formatted = String.format("| %-2d | %-21s | %-9d | %-7s | %-6s |",
                task.getId(),
                truncate(task.getDescription(), 21),
                task.getPriority(),
                task.getTaskType(),
                task.isDone() ? "  ✓  " : "  ○  ");
                System.out.println(formatted);
            }
            updateCounters(); 
    }

    /**
     * Este método auxiliar trunca un string a un determinado largo.
     * Utilizado por los métodos de listado de tareas para que la descripción
     * pueda ser bien presentada en pantalla.
     * @param s Cadena de texto.
     * @param length número entero para el largo a truncar "s".
     * @return
     */
    private String truncate(String s, int length) {
        return s.length() > length ? s.substring(0, length - 1) : String.format("%-" + length + "s", s);
    }
    
    /**
     * Este método actualiza los contadores de tareas pendientes, completadas
     * y todas. Utilizado antes de agregar una nueva tarea y después de eliminar una.
     */
    private void updateCounters() {
        pending = tasks.listPending().size();
        complete = tasks.listComplete().size();
        all = tasks.listAll().size();
    }
    /**
     * Eśte método filtra los tipos de tareas y los presenta en pantalla
     * en un submenú.
     */
    private void filterTasks() {
    boolean inFilterMode = true;
    
    while (inFilterMode) {
        if (filterCounter == 1) {
            System.out.print("\033\143");
            printLogo();
            System.out.println("TAREAS COMPLETADAS: " + complete);
            listCompleteTasks();
        } else if (filterCounter == 2) {
            System.out.print("\033\143");
            printLogo();
            System.out.println("TAREAS PENDIENTES: " + pending);
            listPendingTasks();
        } else if (filterCounter == 3) {
            System.out.print("\033\143");
            printLogo();
            System.out.println("TAREAS EXISTENTES: " + all);
            listAllTasks();
        }
        
        System.out.println("\n f) siguiente filtro      x) volver al menú");
        String filterOption = input.nextLine().trim();
        
        if (filterOption.equals("f")) {
            filterCounter++;
            if (filterCounter > 3) filterCounter = 1;
        } else if (filterOption.equals("x")) {
            inFilterMode = false;
        }
    }
}


}
