package co.edu.ufps.prestamos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CitaRequest(
        @NotNull Long medicoId,
        @NotBlank String nombreMedico) {
}
