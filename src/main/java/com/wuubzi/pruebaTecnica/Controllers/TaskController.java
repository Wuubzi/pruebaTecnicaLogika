package com.wuubzi.pruebaTecnica.Controllers;

import com.wuubzi.pruebaTecnica.DTO.Request.TaskRequestDTO;
import com.wuubzi.pruebaTecnica.DTO.Response.ResponseDTO;
import com.wuubzi.pruebaTecnica.Models.Task;
import com.wuubzi.pruebaTecnica.Services.TaskService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/getAllTasks")
    public ResponseEntity<Page<Task>>  getAllTasks(
            @RequestParam(defaultValue = "0", required = false) int page,
            @RequestParam(defaultValue = "2", required = false) int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String sort
    ){
        return new ResponseEntity<>(taskService.getAllTasks(page,size,search,status,sort), HttpStatus.OK);
    }

    @GetMapping("/getTask")
    public ResponseEntity<Task> getTask(Long idTask){
        return new ResponseEntity<>(taskService.getTask(idTask), HttpStatus.OK);
    }

    @PostMapping("/createTask")
    public ResponseEntity<ResponseDTO> createTask(@RequestBody TaskRequestDTO data, HttpServletRequest request){
        return new ResponseEntity<>(taskService.createTask(data, request), HttpStatus.CREATED);
    }

    @PutMapping("/updateTask")
    public ResponseEntity<ResponseDTO> updateTask(@RequestParam Long idTask, @RequestBody TaskRequestDTO data, HttpServletRequest request){
        return new ResponseEntity<>(taskService.updateTask(idTask, data, request), HttpStatus.OK);
    }

    @DeleteMapping("/deleteTask")
    public ResponseEntity<ResponseDTO> deleteTask(@RequestParam Long idTask, HttpServletRequest request){
        return new ResponseEntity<>(taskService.deleteTask(idTask, request), HttpStatus.OK);
    }
}
