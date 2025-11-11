package com.utn.tareas;
import com.utn.tareas.model.Prioridad;
import com.utn.tareas.service.MensajeService;
import com.utn.tareas.service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
public class TareasApplication implements CommandLineRunner {

    private final TareaService tareaService;
    private final MensajeService mensajeService;
    @Autowired
    public TareasApplication(TareaService tareaService, MensajeService mensajeService, MensajeService mensajeService1) {
        this.tareaService = tareaService;
        this.mensajeService = mensajeService1;
    }

    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
    }

    @Override
    public void run(String... args) {
        mensajeService.mostrarBienvenida();

        // 3. Listar todas las tareas iniciales
        System.out.println("\n--- Listado de todas las tareas iniciales ---");
        tareaService.listarTareas().forEach(tarea -> 
            System.out.println("ID: " + tarea.getId() + " - " + tarea.getDescripcion() + 
                             " [Prioridad: " + tarea.getPrioridad() + 
                             ", Completada: " + (tarea.isCompletada() ? "Sí" : "No") + "]")
        );

        // 4. Agregar una nueva tarea
        System.out.println("\n--- Agregando nueva tarea ---");
        tareaService.agregarTarea("Estudiar Spring Boot", Prioridad.ALTA);

        // 5. Listar tareas pendientes
        System.out.println("\n--- Listado de tareas pendientes ---");
        tareaService.getTareasPendientes().forEach(tarea -> 
            System.out.println("ID: " + tarea.getId() + " - " + tarea.getDescripcion() + 
                             " [Prioridad: " + tarea.getPrioridad() + "]")
        );

        // 6. Marcar una tarea como completada
        System.out.println("\n--- Marcando tarea como completada ---");
        tareaService.finalizarTarea(1L);

        // 7. Mostrar estadísticas
        System.out.println("\n--- Estadísticas ---");
        tareaService.ObtenerEstadisticas();

        // 8. Listar tareas completadas
        System.out.println("\n--- Listado de tareas completadas ---");
        tareaService.getTareasTerminadas().forEach(tarea -> 
            System.out.println("ID: " + tarea.getId() + " - " + tarea.getDescripcion() + 
                             " [Prioridad: " + tarea.getPrioridad() + "]")
        );

        // 9. Mostrar mensaje de despedida
        mensajeService.mostrarDespedida();
    }
}