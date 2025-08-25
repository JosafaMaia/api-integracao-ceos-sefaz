package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response;

import br.gov.ma.sefaz.ceos.api.application.dto.response.ContatoPessoaIntegradaResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.response.EnderecoResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.response.VeiculoResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record PersonIntegratedResponse(
    @JsonProperty("addresses") List<EnderecoResponse> addressList,
    @JsonProperty("vehicles") List<VeiculoResponse> vehicleList,
    @JsonProperty("contacts") List<ContatoPessoaIntegradaResponse> contacts,
    @JsonProperty("personal_data") Pessoa pessoa,
    String origin,
    String originDescription) {}
