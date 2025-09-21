package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.util.Map;

public class TaskStorage {
    private final static String DEFAULT_TASKS_PATH = "src/main/resources/data/tasks.json";

    public Map<String, Task> loadTasks() throws Exception {
        try {
            ObjectMapper objectMapper = getObjectMapper();

            File file = new File(DEFAULT_TASKS_PATH);

            TypeFactory typeFactory = objectMapper.getTypeFactory();

            MapType mapType = typeFactory.constructMapType(Map.class, String.class, Task.class);

            return objectMapper.readValue(file, mapType);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    public void saveTasks(Map<String, Task> tasks) throws Exception {
        try {
            ObjectMapper objectMapper = getObjectMapper();

            File file = new File(DEFAULT_TASKS_PATH);

            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, tasks);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    private ObjectMapper getObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return objectMapper;
    }
}
