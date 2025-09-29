package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.dtos;

import lombok.Builder;

@Builder
public record PckInstitutionsConInput(
    String uf, String municipio, String nome, String cnpj, Integer pagina) {}
