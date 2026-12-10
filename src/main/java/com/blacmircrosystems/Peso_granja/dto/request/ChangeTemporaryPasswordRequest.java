package com.blacmircrosystems.Peso_granja.dto.request;

public record ChangeTemporaryPasswordRequest(

        String newPassword,

        String confirmPassword

) {}
