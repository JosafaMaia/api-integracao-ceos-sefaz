package br.gov.ma.sefaz.ceos.api.domain.entities;

/**
 * Representa a entidade de negócio Pessoa como um registro imutável.
 * Esta é a representação pura do domínio.
 */
public record Person(
        Long id,
        String cpf,
        String name,
        String rg,
        String birthDate
) {
    // Construtor compacto para validações de negócio
    public Person {
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF não pode ser nulo ou vazio.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio.");
        }
    }
}
