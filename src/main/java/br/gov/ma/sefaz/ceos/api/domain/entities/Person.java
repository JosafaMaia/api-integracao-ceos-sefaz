package br.gov.ma.sefaz.ceos.api.domain.entities;

import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import org.springframework.util.StringUtils;

import java.util.List;


public record Person(
        String updatedAt,
        String cpf,
        String name,
        String rg,
        String birthDate,
        String municipality,
        String uf,
        List<String> origin
) {


    public void validarCriteriosDeBusca() {
        if (!StringUtils.hasText(cpf) && !StringUtils.hasText(name) && !StringUtils.hasText(rg)) {
            throw new FiltroInvalidoException("É necessário fornecer ao menos um critério de busca: CPF, Nome ou RG.");
        }
    }
}
