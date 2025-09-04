package br.gov.ma.sefaz.ceos.api.application.controller.pessoa.dto.response;

import br.gov.ma.sefaz.ceos.api.application.dto.response.ContatoResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.response.DadoPessoalResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.response.EnderecoResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.response.VeiculoResponse;
import java.util.List;

public record PersonIntegratedResponse(
    List<EnderecoResponse> addresses,
    List<VeiculoResponse> vehicles,
    List<ContatoResponse> contacts,
    DadoPessoalResponse personal_data,
    String origin,
    String originDescription) {}
