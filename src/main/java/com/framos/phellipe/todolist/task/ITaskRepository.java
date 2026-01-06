package com.framos.phellipe.todolist.task;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ITaskRepository extends JpaRepository<TaskModelo, UUID> {
    List<TaskModelo> findByIdUser(UUID idUser);
}
