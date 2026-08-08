package model;

import contract.Runnable;

public abstract class Task implements Runnable {

    private int id;

    private String description;

    private int priority;

    private boolean done;

    /**
     * Este método construye una nueva tarea.
     * @param id número entero identificador de la tarea
     * @param description descripción de la tarea
     * @param priority número entre 1 y 3
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public Task(int id, String description, int priority){
        validateId(id);
        validateDescription(description);
        validatePriority(priority);
        this.id = id;
        this.description = description.trim();
        this.priority = priority;
        this.done = false;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setDescription(String description) {
        validateDescription(description);
        this.description = description;
    }

    public abstract String getTaskType();

    @Override
    public void markAsDone(){
        this.done = true;
    }

    @Override
    public boolean isDone(){
        return done;
    }
    /*
    Decidí dejar fuera este método. Pues teniendo los getters
    puedo construir la tarea dentro de la clase CliMenu manteniendo
    el principio de separación de responsabilidades.
    
    @Override
    public String getDetails() {
    return id + "|" + description + "|" + priority + "|" + 
           getTaskType() + "|" + getDoneAsString();
    }
    */
    
    public String getDoneAsString() {
        if (done) {
            return "[✓]";
        } return "[ ]";
    }

    /**
     * valida que id sea un número entero mayor que 0.
     * @param id
     */
    private void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("id debe ser mayor que 0");
        }
    }
    /**
     * valida que description no esté vacía.
     * @param description
     */
    private void validateDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Descripción de tarea no puede estar vacía");
        }  
    }
    /**
     * valida que prioridad se encuentre entre 1 y 3
     */

    private void validatePriority(int priority) {
        if (priority < 1 || priority > 3) {
            throw new IllegalArgumentException("Prioridad debe ser un número entre 1 y  3");
        }
    }
}
