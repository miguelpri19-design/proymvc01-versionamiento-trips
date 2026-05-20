package com.claseafe.proymvc01.repository;

import com.claseafe.proymvc01.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
