package com.Dairy.Dairydemo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(CustomerException.class)
    public ResponseEntity<Map<String, Object>> customerHandler(CustomerException customerException)
    {
        Map<String, Object> map= new HashMap<String, Object>();
        map.put("timestamp", LocalDate.now());
        map.put("Error", customerException.getMessage());
        map.put("HTTPStatus", HttpStatus.NOT_FOUND.value());
        return new ResponseEntity<>(map, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(FarmerException.class)
    public ResponseEntity<ErrorComponent> farmerHandler(CustomerException farmerException)
    {
        ErrorComponent component = new ErrorComponent(
                LocalDateTime.now(),
                farmerException.getMessage(),
                ""+HttpStatus.NOT_FOUND.value()
        );
        return new ResponseEntity<>(component,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler (OwnerException.class)
            public ResponseEntity<ErrorComponent> ownerHandler(OwnerException ownerException)
    {
        ErrorComponent component=new ErrorComponent(LocalDateTime.now(), ownerException.getMessage(), ""+HttpStatus.NOT_FOUND.value());
        return new ResponseEntity<>(component, HttpStatus.NOT_FOUND);
    }

}
