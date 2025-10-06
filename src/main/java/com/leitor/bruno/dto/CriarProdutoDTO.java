package com.leitor.bruno.dto;

public record CriarProdutoDTO(
    String codigo,
    String nome,
    String validade,
    String quantidade,
    String categoria // nova propriedade
) {}