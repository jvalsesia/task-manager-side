package com.github.jvalsesia.taskmanagerside.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;


import java.util.List;
import java.util.Map;


@ConfigurationProperties(prefix = "task-manager-side")
@Getter
@Setter
public class TasksContactInfoDto {
    private String message;
    private Map<String, String> contactDetails;
    private List<String> onCallSupport;
}

