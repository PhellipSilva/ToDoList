package com.framos.phellipe.todolist.task;

import com.framos.phellipe.todolist.utils.Utils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


import java.time.LocalDateTime;
import java.util.UUID;


@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private ITaskRepository taskRepository;

    @PostMapping("/")
    public ResponseEntity create(@RequestBody TaskModelo taskModelo, HttpServletRequest request){
        System.out.println("Chegou no controller");
        var idUser = request.getAttribute("idUser");
        taskModelo.setIdUser((UUID) idUser);


        //VALIDAÇÃO DA DATA
        var currentDate = LocalDateTime.now();
        if(currentDate.isAfter(taskModelo.getComeco()) || currentDate.isAfter(taskModelo.getFim()) ) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body
                    ("A data de inicio / a data de termino deve ser maior que a atual.");
        }

        if(taskModelo.getComeco().isAfter(taskModelo.getFim())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body
                    ("A data de inicio deve ser menor que a data de termino");
        }

        var task = this.taskRepository.save(taskModelo);
        return ResponseEntity.status(HttpStatus.OK).body(task);
    }

    //LISTA DE TAREFA
    @GetMapping("/")
    public List<TaskModelo> list(HttpServletRequest request){
        var idUser = request.getAttribute("idUser");
        var tasks = this.taskRepository.findByIdUser((UUID) idUser);
        return tasks;
    }


    //ALTERAR A TAREFA
    @PutMapping("/{id}")
    public ResponseEntity update(@RequestBody TaskModelo taskModelo, HttpServletRequest request, @PathVariable UUID id){

        var task = this.taskRepository.findById(id).orElse(null);

        if(task == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Essa tarefa nao foi encontrada");
        }

        var idUser = request.getAttribute("idUser");

        if(!task.getIdUser().equals(idUser)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Esse usuario nao pode alterar essa tarefa");
        }

        Utils.copyNonNullProperties(taskModelo, task);
        var taskUptated = this.taskRepository.save(task);
        return ResponseEntity.ok().body(taskUptated);
    }
}
