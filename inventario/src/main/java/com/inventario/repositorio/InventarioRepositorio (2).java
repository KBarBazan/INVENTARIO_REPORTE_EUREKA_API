package com.inventario.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventario.entidad.Inventario;

public interface InventarioRepositorio extends JpaRepository<Inventario, Integer>{

}