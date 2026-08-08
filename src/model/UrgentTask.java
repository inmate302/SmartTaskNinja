package model;

/**
 * 
 * UrgentTask
 * 
 * La clase UrgentTask extiende a la clase Task haciendo un override
 * sobre su método getTaskType para retornar el tipo de tarea en forma 
 * de cadena de texto "URGENTE" cuando el valor de la prioridad sea 3.
 */
public class UrgentTask extends Task{

    public UrgentTask(int id, String description, int priority) {
        super(id, description, priority);
    }

    @Override
    public String getTaskType() {
        if  (getPriority() == 3) {
            return "URGENTE";
        }
        return "NORMAL";
    }
}
