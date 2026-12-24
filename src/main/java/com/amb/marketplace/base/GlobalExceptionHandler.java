package com.amb.marketplace.base;

import com.amb.marketplace.base.exception.BadRequestException;
import com.amb.marketplace.base.exception.ConflictException;
import com.amb.marketplace.base.exception.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<MarcketplaceError> handleNotFound(ResourceNotFoundException ex,
                                                   HttpServletRequest request) {
        return build(HttpStatus.NOT_FOUND, "Não encontrado", ex.getMessage(), request, null);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<MarcketplaceError> handleConstraintViolation(ConstraintViolationException ex,
                                                              HttpServletRequest request) {
        Map<String, String> campos = new LinkedHashMap<>();
        ex.getConstraintViolations().forEach(v -> {
            String caminho = v.getPropertyPath().toString();
            String parametro = caminho.substring(caminho.lastIndexOf('.') + 1);
            campos.put(parametro, v.getMessage());
        });

        return build(HttpStatus.BAD_REQUEST, "Parâmetros inválidos",
                "Um ou mais parâmetros são inválidos", request, campos);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MarcketplaceError> handleValidation(MethodArgumentNotValidException ex,
                                                     HttpServletRequest request) {
        Map<String, String> campos = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> campos.put(e.getField(), e.getDefaultMessage()));

        return build(HttpStatus.BAD_REQUEST, "Dados inválidos",
                "Um ou mais campos são inválidos", request, campos);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<MarcketplaceError> handleConflict(
            ConflictException ex,
            HttpServletRequest request) {

        return build(HttpStatus.CONFLICT, "Conflito", ex.getMessage(),
                request, null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MarcketplaceError> handleGeneric(Exception ex, HttpServletRequest request) {
        log.error("Erro inesperado em {}", request.getRequestURI(), ex);

        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno",
                "Ocorreu um erro inesperado. Tente novamente mais tarde.", request, null);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<MarcketplaceError> handleUnreadable(HttpMessageNotReadableException ex,
                                                     HttpServletRequest request) {
        return build(HttpStatus.BAD_REQUEST, "Requisição inválida",
                "O corpo da requisição está malformado ou com tipos incorretos", request, null);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<MarcketplaceError> handleTypeMismatch(MethodArgumentTypeMismatchException ex,
                                                       HttpServletRequest request) {
        String mensagem = "O parâmetro '" + ex.getName() + "' possui um valor inválido";
        return build(HttpStatus.BAD_REQUEST, "Parâmetro inválido", mensagem, request, null);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<MarcketplaceError> handleBadRequestException(BadRequestException ex, HttpServletRequest request) {
        return build(HttpStatus.BAD_REQUEST, "Dados inválidos",
                ex.getMessage(),
                request, null);
    }



    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<MarcketplaceError> handleDataIntegrity(DataIntegrityViolationException ex,
                                                        HttpServletRequest request) {
        log.warn("Violação de integridade em {}: {}", request.getRequestURI(),
                ex.getMostSpecificCause().getMessage());

        return build(HttpStatus.CONFLICT, "Conflito de dados",
                "Não foi possível concluir a operação devido a um conflito com os dados existentes.",
                request, null);
    }

    private ResponseEntity<MarcketplaceError> build(HttpStatus status, String erro, String mensagem,
                                           HttpServletRequest request, Map<String, String> campos) {
        MarcketplaceError body = new MarcketplaceError(LocalDateTime.now(), status.value(), erro,
                mensagem, request.getRequestURI(), campos);

        return ResponseEntity.status(status).body(body);
    }
}