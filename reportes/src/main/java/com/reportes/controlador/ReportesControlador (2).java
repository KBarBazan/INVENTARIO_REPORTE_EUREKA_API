package com.reportes.controlador;

import com.reportes.servicio.ReportesServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reportes")
public class ReportesControlador {

    @Autowired
    private ReportesServicio servicio;

    @GetMapping("/resultados")
    public String reporteResultados() {
        return servicio.reporteGeneral();
    }
}