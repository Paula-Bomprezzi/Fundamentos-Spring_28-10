package com.utn.tareas.repositoy;
import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository  {

   private final List<Tarea> tareas = new ArrayList<>();
    private AtomicLong nextId;

   public TareaRepository(){
       this.tareas.add(Tarea.builder().id(1L).descripcion("tp REDES").prioridad(Prioridad.MEDIA).build());
       this.tareas.add(Tarea.builder().id(2L).descripcion("comprar pan").prioridad(Prioridad.BAJA).build());
       this.tareas.add(Tarea.builder().id(3L).descripcion("arreglar auto").prioridad(Prioridad.ALTA).build());
       this.tareas.add(Tarea.builder().id(4L).descripcion("Buscar vestido").prioridad(Prioridad.MEDIA).build());


       long maxId = tareas.stream()
               .mapToLong(Tarea::getId)
               .max()
               .orElse(0L);
       this.nextId = new AtomicLong(maxId + 1);
   }

    public void guardarTarea(Tarea tarea) {
        tarea.setId(nextId.getAndIncrement()); // asigna ID único y lo incrementa
        this.tareas.add(tarea);
        System.out.println("Tarea: " + tarea.getDescripcion() + " guardada con éxito! (ID=" + tarea.getId() + ")");
    }

public List<Tarea> getTareas(){
    return Collections.unmodifiableList(tareas);
}

public Optional<Tarea> getTareaPorId(Long id) {
       return tareas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
}

    public void eliminarTarea(Long id) {

       boolean eliminada = tareas.removeIf(t -> t.getId().equals(id));

        if (eliminada) {
            System.out.println("Tarea con id " + id + " eliminada exitosamente!");
        } else {
            System.err.println("Error: No se encontró la tarea con id " + id);
        }
    }

}
