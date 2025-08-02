package com.Dairy.Dairydemo.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorComponent {
    LocalDateTime time;
    String message;
    String status;
}
