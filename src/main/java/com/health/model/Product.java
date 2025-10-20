package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @Column(name = "id_product")
    private Integer idProduct;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 255, message = "La descripción debe tener entre 5 y 255 caracteres")
    @Column(name = "description", nullable = false, length = 255)
    private String description;

    @NotBlank(message = "La presentación es obligatoria")
    @Size(max = 50, message = "La presentación no debe exceder 50 caracteres")
    @Column(name = "presentation", length = 50)
    private String presentation;

    @NotNull(message = "El precio unitario es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Column(name = "unit_price", nullable = false)
    private Double unitPrice;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Column(name = "stock")
    private Integer stock;

    @Future(message = "La fecha de expiración debe ser futura")
    @NotNull(message = "La fecha de expiración es obligatoria")
    @Column(name = "expired")
    private LocalDate expired;

    @NotNull(message = "La categoría es obligatoria")
    @ManyToOne
    @JoinColumn(name = "id_category", nullable = false,
            foreignKey = @ForeignKey(name = "FK_PRODUCT_CATEGORY"))
    private Category category;

    @NotNull(message = "La familia es obligatoria")
    @ManyToOne
    @JoinColumn(name = "id_family", nullable = false,
            foreignKey = @ForeignKey(name = "FK_PRODUCT_FAMILY"))
    private Family family;

    @NotNull(message = "El laboratorio es obligatorio")
    @ManyToOne
    @JoinColumn(name = "id_laboratory", nullable = false,
            foreignKey = @ForeignKey(name = "FK_PRODUCT_LABORATORY"))
    private Laboratory laboratory;
}