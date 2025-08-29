package br.gov.ma.sefaz.ceos.api.domain.entities;

public record Veiculo(
    String tipo,
    String ano,
    String modelo,
    String placa,
    String placaAnterior,
    String renavam,
    String chassi,
    String dataInicio,
    String dataFim) {}
