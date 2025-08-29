package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.time.LocalDate;

import br.gov.ma.sefaz.ceos.api.domain.entities.enums.TipoContato;

public record Contato(
    LocalDate dataCriacao, LocalDate dataAtualizacao, String contato, String telefone, String email, TipoContato tipoContato) {}
