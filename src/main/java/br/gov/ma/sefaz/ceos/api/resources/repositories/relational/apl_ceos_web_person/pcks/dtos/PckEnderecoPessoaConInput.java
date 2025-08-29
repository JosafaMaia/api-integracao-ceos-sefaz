package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import java.time.LocalDate;

public record PckEnderecoPessoaConInput(
    LocalDate dataInicial,
    LocalDate dataFinal,
    Integer pagina,
    String logradouro,
    String numero,
    String bairro,
    String municipio,
    String uf,
    String cep) {}
