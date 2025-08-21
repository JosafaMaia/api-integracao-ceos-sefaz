package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetAddress {
    private String dataCriacao;
    private String dataAtualizacao;
    private String logradouro;
    private String numero;
    private String bairro;
    private String complemento;
    private String municipio;
    private String uf;
    private String cep;
}
