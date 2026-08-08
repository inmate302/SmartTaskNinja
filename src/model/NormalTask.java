package model;

/**
 * 
 * NormalTask
 * 
 * La clase NormalTask extiende a la clase Task haciendo un override
 * sobre su método getTaskType para retornar el tipo de tarea en forma 
 * de cadena de texto "NORMAL" cuando el valor de la prioridad sea menor a 3.
 */
public class NormalTask extends Task {

    public NormalTask(int id, String description, int priority) {
        super(id, description, priority);
    }

    @Override
    public String getTaskType() {
        if (getPriority() < 3){
            return "NORMAL";
        }
        return "URGENTE";
    }
}
