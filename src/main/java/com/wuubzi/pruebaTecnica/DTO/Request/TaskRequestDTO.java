package com.wuubzi.pruebaTecnica.DTO.Request;

import com.wuubzi.pruebaTecnica.Enum.Status;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TaskRequestDTO {
    @NotNull
    private String title;
    private String description;
    private Status status;
}
