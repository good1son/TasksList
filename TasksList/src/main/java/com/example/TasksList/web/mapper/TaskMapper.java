package com.example.TasksList.web.mapper;

import com.example.TasksList.entity.Task;
import com.example.TasksList.web.dto.TaskDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper extends Mappable<Task, TaskDto>{
}