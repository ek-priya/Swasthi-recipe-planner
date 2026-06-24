package com.swasthi.backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "health_check")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HealthCheck {

    @Id
    private String id;

    private String message;
}
