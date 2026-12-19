package br.com.guilhermesantos.API_CRUD.Exception;

import br.com.guilhermesantos.API_CRUD.DTO.DtoApiErrorException;
import br.com.guilhermesantos.API_CRUD.DTO.DtoApiErrorExceptionCampoVazio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import tools.jackson.databind.ext.javatime.DateTimeParseException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ApiErroException {
    @ExceptionHandler(NoResourceFoundException.class)
    private ResponseEntity<DtoApiErrorException> error_404_notFoundEndpoint(NoResourceFoundException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new DtoApiErrorException(LocalDateTime.now(), HttpStatus.NOT_FOUND, HttpStatus.METHOD_NOT_ALLOWED.getReasonPhrase(), exception.getMessage() + " / Endpoint não encontrado!"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    private ResponseEntity<DtoApiErrorExceptionCampoVazio> error_400_MethodArgumentNotValidException(MethodArgumentNotValidException exception){

        Map<String, String> errors = new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new DtoApiErrorExceptionCampoVazio(LocalDateTime.now(), HttpStatus.BAD_REQUEST, HttpStatus.BAD_GATEWAY.getReasonPhrase(), errors));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    private ResponseEntity<DtoApiErrorException> error_400_DateTimeParseException(HttpMessageNotReadableException exception){
        System.out.println(exception);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new DtoApiErrorException(LocalDateTime.now(), HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.getReasonPhrase(), "Formato de data inválido. Utilize o formato de data como: yyyy-MM-dd"));
    }

    @ExceptionHandler(NoSuchElementException.class)
    private ResponseEntity<DtoApiErrorException> error_500_noSuchElement(NoSuchElementException exception){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new DtoApiErrorException(LocalDateTime.now(), HttpStatus.INTERNAL_SERVER_ERROR, HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), "O ID informado não existe na base"));
    }
}
