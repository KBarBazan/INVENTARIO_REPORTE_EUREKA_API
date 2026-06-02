package com.reportes.cliente;

import com.reportes.dto.ReportesDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "inventario")
public interface ReportesCliente {

    @GetMapping("/inventario")
    List<ReportesDTO> listar();
}