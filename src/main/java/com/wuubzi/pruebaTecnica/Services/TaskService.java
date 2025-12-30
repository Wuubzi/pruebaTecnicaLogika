package com.wuubzi.pruebaTecnica.Services;

import com.wuubzi.pruebaTecnica.DTO.Request.TaskRequestDTO;
import com.wuubzi.pruebaTecnica.DTO.Response.ResponseDTO;
import com.wuubzi.pruebaTecnica.Models.Task;
import com.wuubzi.pruebaTecnica.Models.User;
import com.wuubzi.pruebaTecnica.Repository.TaskRepository;
import com.wuubzi.pruebaTecnica.Utils.DateFormat;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final DateFormat dateFormat;

    @Autowired
    public TaskService(TaskRepository taskRepository,
                       DateFormat dateFormat) {
        this.taskRepository = taskRepository;
        this.dateFormat = dateFormat;
    }

    public Page<Task>getAllTasks(int page, int size, String search, String status, String sort) {

        Sort sortOrder = Sort.by(Sort.Direction.DESC, "createdAt");

        if (sort != null && !sort.isBlank()) {
            if (sort.equalsIgnoreCase("asc")) {
                sortOrder = Sort.by(Sort.Direction.ASC, "createdAt");
            } else if (sort.equalsIgnoreCase("desc")) {
                sortOrder = Sort.by(Sort.Direction.DESC, "createdAt");
            }
        }

        Pageable pageable = PageRequest.of(page, size, sortOrder);

        Specification<Task> spec = (root, query, cb) -> cb.conjunction();
        if (search != null && !search.isBlank()) {
            String like = "%" + search.toLowerCase() + "%";
            spec = spec.and((root, query, cb) ->
                    cb.or(
                            cb.like(cb.lower(root.get("title")), like),
                            cb.like(cb.lower(root.get("description")), like)
                    )
            );
        }

       if (status != null && !status.isBlank()) {
           spec = spec.and((root, query, cb) -> cb.equal(root.get("status"), status));
       }

        return taskRepository.findAll(spec,pageable);
    }

    public Task getTask(Long idTask) {
        Optional<Task> taskOptional = taskRepository.findById(idTask);
        if (taskOptional.isEmpty()) {
            throw new EntityNotFoundException("Task no encontrada");
        }

        return taskOptional.get();
    }

    public ResponseDTO createTask(TaskRequestDTO data, HttpServletRequest request) {
        Task task = new Task();
        task.setTitle(data.getTitle());
        task.setDescription(data.getDescription());
        task.setStatus(String.valueOf(data.getStatus()));
        taskRepository.save(task);

        return getresponseDTO("Task Creada Correctamente", 201, request);
    }

    public ResponseDTO updateTask(Long idTask, TaskRequestDTO data, HttpServletRequest request) {
        Optional<Task> taskOptional = taskRepository.findById(idTask);
        if (taskOptional.isEmpty()) {
            throw new EntityNotFoundException("Task no encontrada");
        }
        Task task = getTask(idTask);
        task.setTitle(data.getTitle());
        task.setDescription(data.getDescription());
        task.setStatus(String.valueOf(data.getStatus()));
        taskRepository.save(task);
        return getresponseDTO("Task Actualizada Correctamente", 200, request);
    }

    public ResponseDTO deleteTask(Long idTask, HttpServletRequest request) {
        Optional<Task> taskOptional = taskRepository.findById(idTask);
        if (taskOptional.isEmpty()) {
            throw new EntityNotFoundException("Task no encontrada");
        }
        taskRepository.deleteById(idTask);
        return getresponseDTO("Task Eliminada Correctamente", 200, request);
    }

    private ResponseDTO getresponseDTO(String message, int status, HttpServletRequest request) {
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setTimestamp(dateFormat.getDate());
        responseDTO.setMessage(message);
        responseDTO.setStatus(status);
        responseDTO.setUrl(request.getRequestURI().replace(request.getContextPath(), ""));
        return responseDTO;
    }

}
