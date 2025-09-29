package br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.dto.response;

public record InstituicaoResponse(
    String name, String cnpj, String legal_nature_code, String municipality, String uf) {}
