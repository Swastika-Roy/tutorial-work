package com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.advices;

import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.Annotations.employeeValidation;
import jakarta.validation.constraints.Future;
import lombok.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Getter
@Setter
@Data
@Builder

public class ApiError {
    private HttpStatus status;
    private String message;
    private List<String> suberrors;
    public ApiError(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    public ApiError(HttpStatus status, String message,List<String> suberrors) {
        this.status = status;
        this.message = message;
        this.suberrors = suberrors;
    }

//    public HttpStatus getStatus() {
//        return status;
//    }

//    public void setStatus(HttpStatus status) {
//        this.status = status;
//    }
public ApiError(HttpStatus status)  {
    this.status = status;
}

    public HttpStatus getStatus() {
        return status;
    }
    public void setStatus(HttpStatus status) {
        this.status = status;
    }




}
