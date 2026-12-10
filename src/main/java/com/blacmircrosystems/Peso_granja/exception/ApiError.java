package com.blacmircrosystems.Peso_granja.exception;

import java.time.LocalDateTime;

public record ApiError(int status, String error, String mesage, LocalDateTime localDateTime) {
}
