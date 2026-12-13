package br.com.guilhermesantos.API_CRUD.DTO;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.Map;

public record DtoApiErrorExceptionCampoVazio (LocalDateTime timesTamp, HttpStatus status, String error, Map<String, String> message) {
}
