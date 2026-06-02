package com.reportes.servicio;

import com.reportes.cliente.ReportesCliente;
import com.reportes.dto.ReportesDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ReportesServicio {

    @Autowired
    private ReportesCliente cliente;

    public String reporteGeneral() {

        List<ReportesDTO> lista = cliente.listar();

        // productos con bajo stock
        String bajoStock = lista.stream()
                .filter(p -> p.getStock() < p.getStockMinimo())
                .map(p -> "Producto: " + p.getProducto()
                        + " | Stock: " + p.getStock()
                        + " | Min: " + p.getStockMinimo())
                .reduce("", (a, b) -> a + "\n" + b);

        //top 3 de productos más caros
        String masCaros = lista.stream()
                .sorted(Comparator.comparing(ReportesDTO::getPrecio).reversed())
                .limit(3)
                .map(p -> "Producto: " + p.getProducto()
                        + " | Precio: " + p.getPrecio())
                .reduce("", (a, b) -> a + "\n" + b);

        return " REPORTE GENERAL\n\n"
                + "PRODUCTOS CON BAJO STOCK:\n" + bajoStock + "\n\n"
                + "PRODUCTOS MÁS CAROS:\n" + masCaros;
    }
}