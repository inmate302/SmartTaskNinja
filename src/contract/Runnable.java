package contract;


/**
 * 
 * Runnable
 * 
 * Esta interfaz incluye los métodos a ser implementados
 * por la clase Task para marcar las tareas como completadas
 * y para consultar el estado de la tarea.
 */
public interface Runnable {

    void markAsDone();

    boolean isDone();

    /**
     * Se consideró usar un método getDetails para regresar los
     * atributos que construyen a una tarea en una cadena de texto
     * concatenada, pero no tan sólo era más fácil para el desarrollo
     * y las pruebas alinear las tareas desde la clase CliMenu, sino
     * que también en un esfuerzo de respetar el principio de única responsasabilidad.
     * No es la responsabilidad de los métodos de la clase Task construir
     * las tareas para ser impresas en pantalla, CliMenu lidia con eso.
     */
}
