package com.inventario.servicio;

import java.util.List;
import com.inventario.entidad.Inventario;

public interface InventarioServicio {

    List<Inventario> listar();

    Inventario guardar(Inventario inventario);

}