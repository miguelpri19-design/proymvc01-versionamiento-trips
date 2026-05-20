package com.claseafe.proymvc01.service.db;

import com.claseafe.proymvc01.model.Categoria;
import com.claseafe.proymvc01.repository.CategoriaRepository;
import com.claseafe.proymvc01.service.ICategoriaService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
public class CategoriasServicesJpa implements ICategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriasServicesJpa(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Categoria> buscarTodas() {
        return categoriaRepository.findAll();
    }

    @Override
    public Categoria buscarPorId(Integer id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    @Override
    public void guardar(Categoria categoria) {
        categoriaRepository.save(categoria);
    }

    @Override
    public void eliminar(Integer id) {
        categoriaRepository.deleteById(id);
    }
}
