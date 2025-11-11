package com.utn.tareas.model;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Component;

@Component

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@Builder

@Entity
public class Tarea {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
   public Long id;
   public String descripcion;
   public Prioridad prioridad;
   @Builder.Default
   private boolean completada = false;


}
