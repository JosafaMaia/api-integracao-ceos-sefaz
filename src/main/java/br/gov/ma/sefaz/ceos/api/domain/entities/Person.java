package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.util.List;

/**
 * Representa a entidade de negócio Pessoa como um registro imutável.
 * Esta é a representação pura do domínio.
 */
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

  
}
