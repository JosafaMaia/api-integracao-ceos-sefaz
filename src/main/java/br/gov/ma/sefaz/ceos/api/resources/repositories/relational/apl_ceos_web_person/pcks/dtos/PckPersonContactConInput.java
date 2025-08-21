package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PckPersonContactConInput {
    private String contact;
}
