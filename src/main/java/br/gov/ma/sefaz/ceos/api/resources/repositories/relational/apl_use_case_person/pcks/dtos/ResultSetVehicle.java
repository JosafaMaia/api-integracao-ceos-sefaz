package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetVehicle {
    private String tipo;
    private String ano;
    private String modelo;
    private String placa;
    private String placaAnterior;
    private String renavam;
    private String chassi;
    private String dataInicio;
    private String dataFim;
}
