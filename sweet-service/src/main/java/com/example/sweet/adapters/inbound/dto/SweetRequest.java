package com.example.sweet.adapters.inbound.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class SweetRequest {

    @NotBlank(message = "Nombre es requerido")
    @Size(max = 200)
    private String nombre;

    @NotNull(message = "Precio es requerido")
    private BigDecimal precio;

    @Size(max = 100)
    private String marca;

    @Size(max = 500)
    private String descripcion;

    @NotNull(message = "Categoría es requerida")
    private Long categoriaId;

    private String estado;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
