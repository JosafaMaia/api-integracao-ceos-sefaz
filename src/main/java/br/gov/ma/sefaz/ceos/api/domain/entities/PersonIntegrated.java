package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.util.List;

public record PersonIntegrated(
    List<Endereco> enderecos, List<Veiculo> veiculos, List<Contato> contatos, Origem origem) {}
