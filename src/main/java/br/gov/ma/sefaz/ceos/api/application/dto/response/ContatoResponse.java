package br.gov.ma.sefaz.ceos.api.application.dto.response;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.gov.ma.sefaz.ceos.api.domain.entities.enums.TipoContato;

public record ContatoResponse(
		@JsonProperty("created_at") LocalDate dataCriacao, 
		@JsonProperty("updated_at") LocalDate dataAtualizacao, 
		@JsonProperty("type")TipoContato tipoContato,
		@JsonProperty("value") String contato
		){
}
