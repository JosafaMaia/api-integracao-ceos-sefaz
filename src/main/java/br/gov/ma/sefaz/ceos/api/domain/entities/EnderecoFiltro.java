package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.time.LocalDate;

public record EnderecoFiltro(
    LocalDate dataInicial,
    LocalDate dataFinal,
    Integer pagina,
    String logradouro,
    String numero,
    String bairro,
    String municipio,
    String uf,
    String cep) {}
