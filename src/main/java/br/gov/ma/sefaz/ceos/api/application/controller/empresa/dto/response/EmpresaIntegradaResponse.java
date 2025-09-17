package br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response;

import br.gov.ma.sefaz.ceos.api.application.dto.response.*;
import java.util.List;

public record EmpresaIntegradaResponse(
    List<EnderecoResponse> addresses,
    List<VeiculoResponse> vehicles,
    List<ContatoResponse> contacts,
    DadoEmpresarialResponse corporate_data,
    String origin,
    String originDescription) {}
