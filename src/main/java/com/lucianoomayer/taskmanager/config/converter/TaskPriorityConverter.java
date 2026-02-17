package com.lucianoomayer.taskmanager.config.converter;

import com.lucianoomayer.taskmanager.entity.TaskPriority;
import org.springframework.stereotype.Component;
import org.springframework.core.convert.converter.Converter;

@Component
public class TaskPriorityConverter implements Converter<String, TaskPriority> {
    @Override
    public TaskPriority convert(String source) {
        return TaskPriority.valueOf(source.toUpperCase());
    }
}
