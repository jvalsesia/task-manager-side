package com.github.jvalsesia.taskmanagerside.controller;

import com.github.jvalsesia.taskmanagerside.dto.TasksContactInfoDto;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
public class TasksController {
    private final TasksContactInfoDto tasksContactInfoDto;

    @GetMapping("/contact-info")
    public ResponseEntity<TasksContactInfoDto> getContactInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(tasksContactInfoDto);
    }
}
