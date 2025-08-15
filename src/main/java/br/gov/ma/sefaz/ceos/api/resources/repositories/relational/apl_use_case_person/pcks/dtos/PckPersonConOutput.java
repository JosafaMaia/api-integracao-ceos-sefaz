package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * DTO intermediário que representa os dados de uma única pessoa de forma limpa,
 * após o tratamento inicial do resultado bruto da procedure.
 * Esta classe é usada internamente na camada de persistência antes da conversão para a entidade de domínio.
 */
@Getter
@Setter
public class PckPersonConOutput {
    private String updatedAt;
    private String name;
    private String cpf;
    private String municipality;
    private String uf;
    private String rg;
    private String birthDate;
    private List<String> origin;

}
