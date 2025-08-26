package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response;

import br.gov.ma.sefaz.ceos.api.application.dto.response.DadoPessoalResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.response.EnderecoResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.response.VeiculoResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.*;
import java.util.List;

public record PersonIntegratedResponse(
    List<EnderecoResponse> addresses,
    List<VeiculoResponse> vehicles,
    List<Contato> contacts,
    DadoPessoalResponse personal_data,
    String origin,
    String originDescription) {}
