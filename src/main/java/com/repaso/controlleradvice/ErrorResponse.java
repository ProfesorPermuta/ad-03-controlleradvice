package com.repaso.controlleradvice;

import java.time.LocalDateTime;

/** Estructura estándar de error que devuelve toda la API. */
public record ErrorResponse(int status, String error, String message, String path, LocalDateTime timestamp) {}
