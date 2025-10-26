package com.new_cat.new_catworld.advisor;

import com.new_cat.new_catworld.exception.NotFoundException;
import com.new_cat.new_catworld.util.StandardsResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class AppWideExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<StandardsResponse>  handleNotFoundException(NotFoundException e){

        return new ResponseEntity<StandardsResponse>(new StandardsResponse(404,"fail",e.getMessage()), HttpStatus.NOT_FOUND);
    }
}
