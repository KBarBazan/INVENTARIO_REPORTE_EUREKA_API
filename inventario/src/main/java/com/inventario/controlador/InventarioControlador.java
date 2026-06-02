package com.inventario.controlador;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.inventario.entidad.Inventario;
import com.inventario.servicio.InventarioServicio;

@RestController
@RequestMapping("/inventario")
public class InventarioControlador {

    @Autowired
    private InventarioServicio servicio;

    @GetMapping
    public List<Inventario> listar() {
        return servicio.listar();
    }

    @PostMapping
    public Inventario guardar(@RequestBody Inventario inventario) {
        return servicio.guardar(inventario);
    }

}