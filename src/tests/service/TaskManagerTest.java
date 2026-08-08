package tests.service;

import model.Task;
import model.UrgentTask;
import service.TaskManager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TaskManager Test Suite")
public class TaskManagerTest {
    
    private TaskManager taskManager;
    
    @BeforeEach
    public void setUp() {
        taskManager = new TaskManager();
    }
    
    @Test
    @DisplayName("Debiese agregar una tarea normal con los elementos correctos")
    public void testAddNormalTask() {
        taskManager.addNormalTask("Pasear perritos", 1);
        Task found = taskManager.searchTaskById(1);
        
        assertNotNull(found, "Tarea normal debiese existir");
        assertEquals(1, found.getId(), "ID de tarea debiese ser 1");
        assertEquals("Pasear perritos", found.getDescription(), "Descripción debiese coincidir");
        assertEquals(1, found.getPriority(), "Prioridad debiese ser 1");
        assertFalse(found.isDone(), "Nueva tarea debiese estar no completada");
    }
    
    @Test
    @DisplayName("Debiese agregar una tarea urgente con los elementos correctos")
    public void testAddUrgentTask() {
        taskManager.addUrgentTask("Crear pruebas unitarias!", 3);
        Task found = taskManager.searchTaskById(1);
        
        assertNotNull(found, "Tarea urgente debiese existir");
        assertTrue(found instanceof UrgentTask, "Tarea debiese ser del tipo UrgentTask");
        assertEquals(3, found.getPriority(), "Prioridad debiese ser 3");
    }
        
    @Test
    @DisplayName("Debiese asignar IDs consecutivas")
    public void testConsecutiveIds() {
        taskManager.addNormalTask("Tarea 1", 1);
        taskManager.addNormalTask("Tarea 2", 1);
        taskManager.addNormalTask("Tarea 3", 1);
        
        assertEquals(1, taskManager.searchTaskById(1).getId());
        assertEquals(2, taskManager.searchTaskById(2).getId());
        assertEquals(3, taskManager.searchTaskById(3).getId());
    }
    
    @Test
    @DisplayName("Debiese reutilizar IDs de tareas borradas")
    public void testIdReuse() {
        taskManager.addNormalTask("Tarea 1", 1);
        taskManager.addNormalTask("Tarea 2", 1);
        taskManager.deleteTask(1);
        taskManager.addNormalTask("Tarea 3", 1);
        
        Task tarea3 = taskManager.searchTaskById(1);
        assertEquals("Tarea 3", tarea3.getDescription(), "ID borrada debiese ser reutilizada");
    }
    
    @Test
    @DisplayName("Debiese reutilizar ID más baja disponible al existir multiples espacios")
    public void testIdReuseMultipleGaps() {
        taskManager.addNormalTask("Tarea 1", 1);
        taskManager.addNormalTask("Tarea 2", 1);
        taskManager.addNormalTask("Tarea 3", 1);
        taskManager.deleteTask(1);
        taskManager.deleteTask(3);
        
        taskManager.addNormalTask("Tarea 4", 1);
        assertEquals(1, taskManager.searchTaskById(1).getId(), "Debiese reutilizar ID más baja disponible");
    }
        
    @Test
    @DisplayName("Debiese regresar null para tareas inexistentes")
    public void testSearchNonExistentTask() {
        taskManager.addNormalTask("Tarea 1", 1);
        Task found = taskManager.searchTaskById(99);
        
        assertNull(found, "Tarea inexistente task debiese regresar null");
    }
    
    @Test
    @DisplayName("Debiese borrar una tarea")
    public void testDeleteTask() {
        taskManager.addNormalTask("Tarea 1", 1);
        taskManager.deleteTask(1);
        Task found = taskManager.searchTaskById(1);
        
        assertNull(found, "Tarea borrada no debiese existir");
    }
    
    @Test
    @DisplayName("Debiese manejar intento de borrado de tareas inexistentes")
    public void testDeleteNonExistentTask() {
        taskManager.addNormalTask("Tarea 1", 1);
        taskManager.deleteTask(99);
        
        Task found = taskManager.searchTaskById(99);
        assertNull(found, "Tarea no existente debiese regresar null");
    }
        
    @Test
    @DisplayName("Debiese listar todas las tareas")
    public void testListAllTasks() {
        taskManager.addNormalTask("Rutina de brazos", 1);
        taskManager.addNormalTask("Rutina de piernas", 2);
        taskManager.addUrgentTask("Rutina de nalgas", 3);
        
        java.util.List<Task> all = taskManager.listAll();
        assertEquals(3, all.size(), "Debiese tener 3 tareas");
    }
    
    @Test
    @DisplayName("Debiese regresar lista vacía para gestor vacío")
    public void testListEmptyTaskManager() {
        java.util.List<Task> all = taskManager.listAll();
        
        assertTrue(all.isEmpty(), "Lista debiese estar vacía");
        assertEquals(0, all.size(), "Tamaño debiese ser 0");
    }
        
    @Test
    @DisplayName("Debiese marcar una tarea como completada")
    public void testMarkTaskComplete() {
        taskManager.addNormalTask("Sacar la basura", 1);
        Task task = taskManager.searchTaskById(1);
        
        task.markAsDone();
        assertTrue(task.isDone(), "Tarea debiese estar marcada como completada");
    }
    
    @Test
    @DisplayName("Debiese quedar registro de múltiples tareas terminadas")
    public void testMarkMultipleTasks() {
        taskManager.addNormalTask("Hacer aseo", 1);
        taskManager.addNormalTask("Estudiar", 1);
        taskManager.addNormalTask("Comprar víveres", 1);
        
        taskManager.searchTaskById(1).markAsDone();
        taskManager.searchTaskById(3).markAsDone();
        
        assertTrue(taskManager.searchTaskById(1).isDone());
        assertFalse(taskManager.searchTaskById(2).isDone());
        assertTrue(taskManager.searchTaskById(3).isDone());
    }
    
    @Test
    @DisplayName("Debiese soportar los 3 niveles de prioridad")
    public void testPriorityLevels() {
        taskManager.addNormalTask("Prioridad baja", 1);
        taskManager.addNormalTask("Prioridad media", 2);
        taskManager.addNormalTask("Prioridad alta", 3);
        
        assertEquals(1, taskManager.searchTaskById(1).getPriority());
        assertEquals(2, taskManager.searchTaskById(2).getPriority());
        assertEquals(3, taskManager.searchTaskById(3).getPriority());
    }
    
    @Test
    @DisplayName("Debiese mezclar tareas normales con tareas urgentes")
    public void testMixedTaskTypes() {
        taskManager.addNormalTask("Tarea normal 1", 1);
        taskManager.addUrgentTask("Tarea urgente 1", 3);
        taskManager.addNormalTask("Tarea normal 2", 2);
        
        java.util.List<Task> all = taskManager.listAll();
        assertEquals(3, all.size());
        
        long urgentCount = all.stream().filter(t -> t instanceof UrgentTask).count();
        assertEquals(1, urgentCount);
    }
}
