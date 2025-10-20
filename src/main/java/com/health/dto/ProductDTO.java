package com.health.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class ProductDTO {
    // Getters y Setters COMPLETOS
    private Integer idProduct;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String name;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 255, message = "La descripción debe tener entre 5 y 255 caracteres")
    private String description;

    @NotBlank(message = "La presentación es obligatoria")
    @Size(max = 50, message = "La presentación no debe exceder 50 caracteres")
    private String presentation;

    @NotNull(message = "El precio unitario es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    private Double unitPrice;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @Future(message = "La fecha de expiración debe ser futura")
    @NotNull(message = "La fecha de expiración es obligatoria")
    private LocalDate expired;

    @NotNull(message = "La categoría es obligatoria")
    private Integer categoryId;

    private String categoryName;

    @NotNull(message = "La familia es obligatoria")
    private Integer familyId;

    private String familyName;

    @NotNull(message = "El laboratorio es obligatorio")
    private Integer laboratoryId;

    private String laboratoryName;

    // Constructores
    public ProductDTO() {
    }

    public ProductDTO(Integer idProduct, String name, String description, String presentation,
                      Double unitPrice, Integer stock, LocalDate expired,
                      Integer categoryId, String categoryName,
                      Integer familyId, String familyName,
                      Integer laboratoryId, String laboratoryName) {
        this.idProduct = idProduct;
        this.name = name;
        this.description = description;
        this.presentation = presentation;
        this.unitPrice = unitPrice;
        this.stock = stock;
        this.expired = expired;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.familyId = familyId;
        this.familyName = familyName;
        this.laboratoryId = laboratoryId;
        this.laboratoryName = laboratoryName;
    }

}