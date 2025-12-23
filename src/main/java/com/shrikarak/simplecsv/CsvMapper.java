package com.shrikarak.simplecsv;

import java.io.BufferedReader;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CsvMapper {

    /**
     * Parses the given CSV content into a list of objects of the specified type.
     *
     * @param csvContent The string content of the CSV file.
     * @param type       The class of the objects to create.
     * @param <T>        The type of the objects.
     * @return A list of populated objects.
     * @throws Exception if an error occurs during parsing or object instantiation.
     */
    public <T> List<T> parse(String csvContent, Class<T> type) throws Exception {
        List<T> results = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new StringReader(csvContent));

        // 1. Read header and create column map
        String headerLine = reader.readLine();
        if (headerLine == null) {
            return results; // Empty file
        }
        String[] headers = headerLine.split(",");
        Map<String, Integer> headerMap = new HashMap<>();
        for (int i = 0; i < headers.length; i++) {
            headerMap.put(headers[i].trim(), i);
        }

        // 2. Map fields to column names
        Map<Field, String> fieldMap = new HashMap<>();
        for (Field field : type.getDeclaredFields()) {
            if (field.isAnnotationPresent(CsvColumn.class)) {
                CsvColumn annotation = field.getAnnotation(CsvColumn.class);
                field.setAccessible(true);
                fieldMap.put(field, annotation.name());
            }
        }

        // 3. Read data rows
        String line;
        while ((line = reader.readLine()) != null) {
            String[] values = line.split(",");
            T instance = type.getDeclaredConstructor().newInstance();

            for (Map.Entry<Field, String> entry : fieldMap.entrySet()) {
                Field field = entry.getKey();
                String columnName = entry.getValue();
                Integer index = headerMap.get(columnName);

                if (index != null && index < values.length) {
                    String value = values[index].trim();
                    setFieldValue(field, instance, value);
                }
            }
            results.add(instance);
        }

        return results;
    }

    private void setFieldValue(Field field, Object instance, String value) throws IllegalAccessException {
        Class<?> fieldType = field.getType();
        if (fieldType.equals(String.class)) {
            field.set(instance, value);
        } else if (fieldType.equals(int.class) || fieldType.equals(Integer.class)) {
            field.set(instance, Integer.parseInt(value));
        } else if (fieldType.equals(long.class) || fieldType.equals(Long.class)) {
            field.set(instance, Long.parseLong(value));
        } else if (fieldType.equals(double.class) || fieldType.equals(Double.class)) {
            field.set(instance, Double.parseDouble(value));
        } else if (fieldType.equals(boolean.class) || fieldType.equals(Boolean.class)) {
            field.set(instance, Boolean.parseBoolean(value));
        }
        // Can be extended for more types
    }
}
