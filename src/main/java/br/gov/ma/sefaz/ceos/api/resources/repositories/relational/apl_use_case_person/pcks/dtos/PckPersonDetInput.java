package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PckPersonDetInput {
    private String cpf;
}
