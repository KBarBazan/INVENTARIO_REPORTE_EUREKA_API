package com.reportes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportesDTO {

    private Integer idInventario;
    private String producto;
    private String categoria;
    private Integer stock;
    private Integer stockMinimo;
    private Double precio;
    private String proveedor;
    private String ubicacion;
}