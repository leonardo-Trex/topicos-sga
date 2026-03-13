package br.unitins.topicos1.sga.dto;

import br.unitins.topicos1.sga.model.Regiao;

public record EstadoResponseDTO(
    Long id,
    String sigla,
    String nome,
    Regiao regiao) 
{

}
