package br.unitins.topicos1.sga.service;

import java.util.List;

import br.unitins.topicos1.sga.model.Estado;

public interface EstadoService {
    List<Estado> findAll();
    Estado findById(Long id);
    Estado findBySigla(String sigla);
    List<Estado> findByNome(String nome);
    Estado create(Estado dto);
    void update(Long id, Estado dto);
    void delete(Long id);
}
