package br.gov.ma.sefaz.ceos.api.application.controller.person;


import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.person.mapper.PersonMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.service.PersonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/v1/persons")
@RequiredArgsConstructor
@Tag(name = "Pessoas", description = "Operações para o recurso de Pessoa.")
public class PersonController {

    private final PersonService personService;
    private final PersonMapper personMapper;

    @GetMapping
    @Operation(
            summary = "Busca pessoas",
            description = "Retorna uma lista com todas as pessoas com base nos filtros fornecidos. " +
                    "Este endpoint requer 'startDate', 'endDate', e um dos seguintes: 'cpf', 'name', ou 'rg'."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de pessoas.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonResponse.class))),
            @ApiResponse(responseCode = "400", description = "A requisição não pôde ser atendida, está sintaticamente incorreta ou viola o esquema.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "A autenticação falhou devido a credenciais inválidas.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "O usuário não tem permissão para acessar este recurso.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Ocorreu um erro interno no servidor.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<PersonResponse>> findPersonsByCNPJOrNameOrRG(
            PersonFilter filter
    ) {

        var person = personMapper.toDomain(filter);
        //todo metodo de validacao do dominio par validar se o person estah de acordo
        List<Person> foundPersons = personService.searchPersonsByCNPJOrNameOrRG(person);

        List<PersonResponse> response = foundPersons.stream()
                .map(personMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

}