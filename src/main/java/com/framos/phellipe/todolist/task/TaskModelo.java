package com.framos.phellipe.todolist.task;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "tbTasks")
public class TaskModelo {


    @Id
    @GeneratedValue(generator = "UUID")
    private UUID id;
    private String descricao;

    @Column(length = 50)
    private String titulo;
    private String prioridade;
    private LocalDateTime comeco;
    private LocalDateTime fim;

    private UUID idUser;

     @CreationTimestamp
     private LocalDateTime createdAt;

     public void setTitulo(String titulo) throws Exception{
         if(titulo.length() > 50){
             throw new Exception("O titulo deve conter no maximo 50 caracteres");
         }
         this.titulo = titulo;
     }


}
