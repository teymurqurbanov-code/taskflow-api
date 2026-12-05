package com.taskflow.taskflowapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = {ResourceNotFoundException.class})
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    @ExceptionHandler(value = {MethodArgumentNotValidException.class})
    public ResponseEntity<Map<String , List<String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        Map<String , List<String>> map = new HashMap<>();
        for (ObjectError error : exception.getBindingResult().getAllErrors()){
            String fieldName = ((FieldError) error).getField();
            if(map.containsKey(fieldName)){
                map.put(fieldName , addMapValue(map.get(fieldName), error.getDefaultMessage()));
            }else{
                map.put(fieldName , addMapValue(new ArrayList<>() , error.getDefaultMessage()));
            }
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(map);
    }

    private List<String> addMapValue(List<String> list , String newValue) {
        list.add(newValue);
        return list;
    }
}
