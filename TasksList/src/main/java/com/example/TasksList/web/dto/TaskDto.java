package com.example.TasksList.web.dto;

import com.example.TasksList.web.dto.validation.OnCreate;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


@Data
public class TaskDto {

    @Null(groups = {OnCreate.class})
    private Long id;

    @NotNull(message = "Название не может быть пустым", groups = {OnCreate.class})
    @Length(max = 128, message = "Название не должно превышать 128 символов", groups = {OnCreate.class} )
    private String title;

    @Length(max = 255, message = "Описание не должно превышать 255 символов", groups = {OnCreate.class} )
    private String description;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "dd-MM-yyyy")
    @FutureOrPresent(message = "Дедлайн не может быть раньше текущей даты", groups = OnCreate.class)
    private LocalDate deadline;

    @Null(groups = OnCreate.class)
    @JsonProperty("is_completed")
    private Boolean isCompleted;

}