package com.ProjetoLoginPietro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProjetoLoginPietro.entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}
