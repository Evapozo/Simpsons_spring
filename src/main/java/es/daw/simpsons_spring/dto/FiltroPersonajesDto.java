package es.daw.simpsons_spring.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FiltroPersonajesDto {

    private String lugar;

    private String ocupacion;

    @Min(value = 0, message = "{filtro.edadMax.min}")
    @Max(value = 120, message = "{filtro.edadMax.max}")
    private Integer edadMax;

    private boolean soloFamilia;

    @NotBlank(message = "{filtro.ordenarPor.notBlank}")
    private String ordenarPor = "nombre";

    private boolean descendente;

    @Min(value = 1, message = "{filtro.limite.min}")
    @Max(value = 50, message = "{filtro.limite.max}")
    private Integer limite;
}
