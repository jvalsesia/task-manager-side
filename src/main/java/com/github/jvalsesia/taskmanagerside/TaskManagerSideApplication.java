package com.github.jvalsesia.taskmanagerside;

import com.github.jvalsesia.taskmanagerside.dto.TasksContactInfoDto;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(value = {TasksContactInfoDto.class})
public class TaskManagerSideApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagerSideApplication.class, args);
    }

}
