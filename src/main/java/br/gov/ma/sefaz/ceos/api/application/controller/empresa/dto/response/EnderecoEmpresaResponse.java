package br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record EnderecoEmpresaResponse(
    String name,
    String cnpj,
    String municipality,
    String uf,
    @JsonProperty("state_registration") String registroEstadual,
    String street,
    String number,
    String district,
    String complement,
    String country,
    @JsonProperty("zip_code") String zipCode,
    String latitude,
    String longitude,
    List<String> origin) {}
