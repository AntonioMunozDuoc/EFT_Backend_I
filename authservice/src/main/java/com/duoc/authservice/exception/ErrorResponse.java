package com.duoc.authservice.exception;

import java.time.LocalDateTime;

// Clase para representar la estructura de una respuesta de error
public record ErrorResponse(
        String error,
        String mensaje,
        int status,
        LocalDateTime timestamp
) {}