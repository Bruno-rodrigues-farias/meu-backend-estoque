package com.leitor.bruno.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.leitor.bruno.models.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Buscar produtos por validade exata
    List<Produto> findByValidade(LocalDate validade);

    // Buscar produtos entre duas datas
    List<Produto> findByValidadeBetween(LocalDate inicio, LocalDate fim);

    // Buscar produtos por categoria
    List<Produto> findByCategoriaIgnoreCase(String categoria);
}
