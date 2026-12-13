package br.com.guilhermesantos.API_CRUD.DTO;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record DtoApiErrorException(LocalDateTime timesTamp, HttpStatus status, String error, String message) {
}
