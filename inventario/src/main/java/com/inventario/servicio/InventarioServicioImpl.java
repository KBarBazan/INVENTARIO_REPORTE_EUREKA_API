package com.inventario.servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventario.entidad.Inventario;
import com.inventario.repositorio.InventarioRepositorio;

@Service
public class InventarioServicioImpl implements InventarioServicio{

    @Autowired
    private InventarioRepositorio repositorio;

    @Override
    public List<Inventario> listar() {
        return repositorio.findAll();
    }

    @Override
    public Inventario guardar(Inventario inventario) {
        return repositorio.save(inventario);
    }

}