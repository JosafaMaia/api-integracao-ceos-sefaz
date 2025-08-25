package br.gov.ma.sefaz.ceos.api.application.controller.person;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PessoaRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonIntegratedResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.person.mapper.PersonIntegratedMapper;
import br.gov.ma.sefaz.ceos.api.application.controller.person.mapper.PersonMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.service.PersonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/persons")
@RequiredArgsConstructor
@Tag(name = "Pessoas", description = "Operações para o recurso de Pessoa.")
public class PersonController {

  private final PersonService personService;
  private final PersonMapper personMapper;
  private final PersonIntegratedMapper personIntegratedMapper;

  @GetMapping
  @Operation(
      summary = "Busca pessoas",
      description =
          "Retorna uma lista com todas as pessoas com base nos filtros fornecidos. "
              + "Este endpoint requer 'startDate', 'endDate', e um dos seguintes: 'cpf', 'name', ou 'rg'.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de pessoas.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PersonResponse.class))),
        @ApiResponse(
            responseCode = "400",
            description =
                "A requisição não pôde ser atendida, está sintaticamente incorreta ou viola o esquema.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(
            responseCode = "401",
            description = "A autenticação falhou devido a credenciais inválidas.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(
            responseCode = "403",
            description = "O usuário não tem permissão para acessar este recurso.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(
            responseCode = "500",
            description = "Ocorreu um erro interno no servidor.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)))
      })
  public ResponseEntity<List<PersonResponse>> buscarPessoasPorCnpjOuNomeOuRg(
      PessoaRequest pessoaRequest) {

    var pessoaFiltro = personMapper.pessoaRequestToPessoaFiltro(pessoaRequest);
    var pessoa = Pessoa.builder().pessoaFiltro(pessoaFiltro).build();
    List<Pessoa> foundPessoas = personService.buscarPessoasPorCpfOuRgOuNome(pessoa);

    List<PersonResponse> response =
        foundPessoas.stream().map(personMapper::toResponse).collect(Collectors.toList());

    return ResponseEntity.ok(response);
  }

  @GetMapping("/{person_document}")
  @Operation(
      summary = "Busca dados de uma pessoa através do CPF",
      description =
          "Retorna lista de endereços e veículos, contatos, origem e dados da pessoa a partir do CPF. "
              + "Este endpoint requer 'cpf'.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Dados pessoais.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PersonIntegratedResponse.class))),
        @ApiResponse(
            responseCode = "400",
            description =
                "A requisição não pôde ser atendida, está sintaticamente incorreta ou viola o esquema.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(
            responseCode = "401",
            description = "A autenticação falhou devido a credenciais inválidas.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(
            responseCode = "403",
            description = "O usuário não tem permissão para acessar este recurso.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(
            responseCode = "500",
            description = "Ocorreu um erro interno no servidor.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)))
      })
  public ResponseEntity<PersonIntegratedResponse> findPersonByCPF(
      @PathVariable String person_document) {

    PessoaRequest filter = PessoaRequest.builder().cpf(person_document).build();
    var person = personIntegratedMapper.toDomain(filter);

    var personSearched = personService.searchPersonDataByCPF(person);

    PersonIntegratedResponse response = personIntegratedMapper.toResponse(personSearched);

    return ResponseEntity.ok(response);
  }
}
