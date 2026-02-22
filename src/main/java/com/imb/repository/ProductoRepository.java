package com.imb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.imb.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

}


