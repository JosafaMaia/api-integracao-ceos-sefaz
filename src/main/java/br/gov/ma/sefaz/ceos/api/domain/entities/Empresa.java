package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.util.List;
import lombok.Builder;

@Builder
public record Empresa(
    DadoEmpresarial dadoEmpresarial,
    List<Origem> origens,
    List<Endereco> enderecos,
    List<Veiculo> veiculos,
    List<Contato> contatos,
    Endereco endereco) {}
