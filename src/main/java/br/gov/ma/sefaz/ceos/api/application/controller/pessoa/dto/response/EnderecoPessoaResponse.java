package br.gov.ma.sefaz.ceos.api.application.controller.pessoa.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record EnderecoPessoaResponse(
    String name,
    String cpf,
    String municipality,
    String uf,
    String street,
    String number,
    String district,
    String complement,
    String country,
    @JsonProperty("zip_code") String zipCode,
    String latitude,
    String longitude,
    List<String> origin) {}
