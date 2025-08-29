package br.gov.ma.sefaz.ceos.api.domain.entities;

public record Endereco(
    String dataCriacao,
    String dataAtualizacao,
    String logradouro,
    String numero,
    String bairro,
    String complemento,
    String municipio,
    String uf,
    String cep,
    String pais,
    String latitude,
    String longitude) {}
