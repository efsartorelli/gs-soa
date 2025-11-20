package br.edu.unifg.monitoring.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ReadingCreateDTO {

    @NotNull
    @Positive
    private Double value;

    public ReadingCreateDTO() {}

    public ReadingCreateDTO(Double value) { this.value = value; }

    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }
}
