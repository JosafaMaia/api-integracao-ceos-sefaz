package br.gov.ma.sefaz.ceos.api.domain.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public record Endereco(
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") LocalDate dataCriacao,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") LocalDate dataAtualizacao,
    String logradouro,
    String numero,
    String bairro,
    String complemento,
    String municipio,
    String uf,
    String cep,
    String pais,
    String latitude,
    String longitude) {}
