package service;

import java.util.ArrayList;
import java.util.List;

import model.Task;
import model.NormalTask;
import model.UrgentTask;

/**
* Gestor de Tareas
* 
* <p> Su única responsabilidad es manejar la colección: agregar,
* buscar, listar, completar y eliminar tareas. No imprime menús
* ni lee el teclado</p<.
*/
    
public class TaskManager {
    /**
     * Lista polimórfica: permite guardar tareas normales y urgentes
     */
    private final List<Task> tasks;

    /**
     * próximo identificador disponible
     */

    private int nextId;

    /**
     * Construye un gestor vacío
     */
    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    /**
     * Crea y agrega una nueva tarea normal
     * @param nombre descripción de la tarea
     * @param prioridad prioridad entre 1 y 3
     * @param responsable persona responsable
     * @return objeto creado y agregado
     */
    public NormalTask addNormalTask(String description, int priority) {
        updateNextId();
        NormalTask newTask = new NormalTask(nextId, description, priority);
        tasks.add(newTask);
        return newTask;
    }
    /**
     * Crea y agrega una nueva tarea urgente
     * @param nombre descripción de la tarea
     * @param prioridad prioridad entre 1 y 3
     * @return objeto creado y agregado
     */
    public UrgentTask addUrgentTask(String description, int priority) {
        updateNextId();
        UrgentTask newTask = new UrgentTask(nextId, description, priority);
        tasks.add(newTask);
        return newTask;
    }

    /**
     * Obtiene una copia de todas las tareas
     * <p> Se devuelve una copia para proteger la lista interna
     * y así se refuerza el encapsulamiento>/p>
     * @return nueva lista con todas las tareas.
     */
    public List<Task> listAll(){
        return new ArrayList<>(tasks);
    }

    /**
     * Obtiene solamente las tareas pendientes.
     * @return lista de tareas no completadas
     */
    public List<Task> listPending(){
        List<Task> pending = new ArrayList<>();
        for (Task task : tasks) {
            if(!task.isDone()) {
                pending.add(task);
            }
        }
        return pending;
    }

    /**
     * Obtiene solamente las tareas completadas.
     * @return lista de tareas completadas
     */
    public List<Task> listComplete(){
        List<Task> complete = new ArrayList<>();
        for (Task task : tasks) {
            if(task.isDone()) {
                complete.add(task);
            }
        }
        return complete;
    }
    /**
     * Busca una tarea por su identificador.
     * @param id identificador buscado.
     * @return tarea encontrada o {@code null} si no encuentra.
     */
    public Task searchTaskById(int id) {
        for (Task task : tasks) {
           if (task.getId() == id) {
            return task;
           }
        }
        return null;
    }
    /**
     * Marca una tarea como completada.
     * @param id identificador de la tarea
     * @return {@code true} si se encuentra y se completa
     * {@code false} si no existe o es null.
     */
    public boolean markAsComplete(int id){
        Task foundTask = searchTaskById(id);
        if (foundTask == null) {
            return false;
        }
        foundTask.markAsDone();
        return true;
    }
    /**
     * Elimina una tarea usando su identificador.
     * @param id identificador de la tarea.
     * @return {@code true} si fue eliminada y 
     * {@code false} si no existe. 
     */
    public boolean deleteTask(int id) {
        for (int pos = 0; pos < tasks.size(); pos++) {
            Task currentTask = tasks.get(pos);

            if (currentTask.getId() == id) {
                tasks.remove(pos);
                updateNextId();
                return true;
            }
        }
        return false;
    }
    /**
     * Informa cuantas tareas existen.
     * @return cantidad de tareas guardadas.
     */
    /*public int taskCount() {
        return tasks.size();
    }
    /**
     * Incrementa la variable availableId hasta que encuentra una id
     * no existente y la asigna a nextId
     */
    private void updateNextId() {
        int availableId = 1;
        while (searchTaskById(availableId) != null) {
            availableId++;
        }
        nextId = availableId;
    }

}