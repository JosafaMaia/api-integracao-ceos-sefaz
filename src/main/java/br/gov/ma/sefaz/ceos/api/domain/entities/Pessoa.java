package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.util.List;
import lombok.Builder;

@Builder
public record Pessoa(
    DadoPessoal dadoPessoal,
    List<Endereco> enderecos,
    List<Veiculo> veiculos,
    List<Contato> contatos,
    List<Origem> origens,
    PessoaFiltro pessoaFiltro) {}
