package br.gov.ma.sefaz.ceos.api.domain.entities;

public record Vehicle(
        String type,
        String year,
        String brandModel,
        String plate,
        String previousPlate,
        String renavam,
        String chassi,
        String startDate,
        String endDate
) {
}
