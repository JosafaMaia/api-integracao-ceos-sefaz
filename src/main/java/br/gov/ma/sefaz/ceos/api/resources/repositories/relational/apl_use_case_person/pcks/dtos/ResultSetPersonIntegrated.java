package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPersonIntegrated {
    String dataAtualizacao;
    String nome;
    String cpf;
    String municipio;
    String uf;
    String rg;
    String dataNascimento;
}
