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
import jakarta.validation.Valid;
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
@Tag(name = "Persons", description = "Operations for the Person resource.")
public class PersonController {

    private final PersonService personService;
    private final PersonMapper personMapper;

    @GetMapping
    @Operation(
            summary = "Retrieves persons",
            description = "Returns a list with all persons based on the provided filters. " +
                    "This endpoint requires 'start_date', 'end_date', and one of 'cpf', 'name', or 'rg'."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of persons.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonResponse.class))),
            @ApiResponse(responseCode = "400", description = "Request cannot be met, syntactically incorrect or violates the schema.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication failed due to invalid authentication credentials.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "User does not have scope to access this resource.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "An internal server error occurred.",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<PersonResponse>> findPersons(
            @Valid PersonFilter filter
    ) {

        List<Person> foundPersons = personService.findWithFilters(filter);

        List<PersonResponse> response = foundPersons.stream()
                .map(personMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

}