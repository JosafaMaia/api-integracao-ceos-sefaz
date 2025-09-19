package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import java.time.LocalDate;

public record PckEnderecoEmpresaConInput(
    LocalDate dataInicial,
    LocalDate dataFinal,
    Integer pagina,
    String logradouro,
    String numero,
    String bairro,
    String municipio,
    String uf,
    String cep) {}
