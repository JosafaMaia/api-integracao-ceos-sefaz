package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetContact {
    private LocalDate dataCriacao;
    private LocalDate dataAtualizacao;
    private String contato;
    private String tipoContato;
}
