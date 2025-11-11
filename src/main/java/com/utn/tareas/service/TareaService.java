package com.utn.tareas.service;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.repositoy.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

private TareaRepository tareaRepository;

    @Value("${app.nombre}")
    private String nombreAplicacion;

    @Value("${app.max-tareas}")
    private int maxTareas;

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;

    @Autowired
    public TareaService(TareaRepository tareaRepository){
        this.tareaRepository = tareaRepository;
    }

    public void agregarTarea(String descripcion, Prioridad prioridad) {
        // Validar que no se supere el límite máximo de tareas
        if (tareaRepository.getTareas().size() >= maxTareas) {
            System.err.println("Error: No se puede agregar más tareas. Límite máximo alcanzado: " + maxTareas + " tareas, actualice a la versión PRO para extender el límite");
            return;
        }
        
        Tarea nueva = Tarea.builder()
                .descripcion(descripcion)
                .prioridad(prioridad)
                .build();
        tareaRepository.guardarTarea(nueva);
    }

    public List<Tarea> listarTareas() {
        return tareaRepository.getTareas();
    }

    public List<Tarea> getTareasPendientes() {
        return tareaRepository.getTareas().stream()
                .filter(t -> !t.isCompletada())
                .toList();
    }

    public List<Tarea> getTareasTerminadas() {
        return tareaRepository.getTareas().stream()
                .filter(Tarea::isCompletada)
                .toList();
    }

    public void finalizarTarea(Long id) {
        tareaRepository.getTareaPorId(id)
                .ifPresentOrElse(
                        tarea -> {
                            tarea.setCompletada(true);
                            System.out.println("Tarea "+ tarea.getDescripcion()+" con id " + id + " finalizada exitosamente!");
                        },
                        () -> System.err.println("Error: No se encontró la tarea con id " + id)
                );
    }


    //Obtener estadísticas (retorna String formateado con: total, completadas,pendientes)

    public void ObtenerEstadisticas(){
        // Verificar si se deben mostrar estadísticas según la configuración
        if (!mostrarEstadisticas) {
            System.out.println("Las estadísticas están deshabilitadas en la configuración.");
            return;
        }
        
        System.out.println("=====================ObtenerEstadisticas=====================");
        System.out.println( "Total de tareas: " + listarTareas().size() +"\n"+
        "Cantidad de Tareas completadas: " + getTareasTerminadas().size() +"\n"+
        "Cantidad de Tareas pendientes: " + getTareasPendientes().size()+"\n"+
        " --> De las tareas pendientes, tenés: "+"\n");

        long alta = getTareasPendientes().stream()
                .filter(t -> t.getPrioridad() == Prioridad.ALTA)
                .count();
        long media = getTareasPendientes().stream()
                .filter(t -> t.getPrioridad() == Prioridad.MEDIA)
                .count();
        long baja = getTareasPendientes().stream()
                .filter(t -> t.getPrioridad() == Prioridad.BAJA)
                .count();

        System.out.println("       -> "+ alta +" con prioridad ALTA ");
        System.out.println("       -> "+ media +" con prioridad MEDIA ");
        System.out.println("       -> "+ baja +" con prioridad BAJA ");

        System.out.println( "Tu progreso es del " + (getTareasTerminadas().size() * 100.0)/listarTareas().size() + "%" );

    }

    // Método para imprimir las propiedades de configuración
    public void imprimirConfiguracion() {
        System.out.println("=====================Configuración de la Aplicación=====================");
        System.out.println("Nombre de la aplicación: " + nombreAplicacion);
        System.out.println("Límite máximo de tareas: " + maxTareas);
        System.out.println("Mostrar estadísticas: " + mostrarEstadisticas);
        System.out.println("Tareas actuales: " + tareaRepository.getTareas().size() + " / " + maxTareas);
        System.out.println("=======================================================================");
    }

}
