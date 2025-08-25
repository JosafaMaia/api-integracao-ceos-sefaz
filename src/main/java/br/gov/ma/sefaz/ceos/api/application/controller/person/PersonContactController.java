package br.gov.ma.sefaz.ceos.api.application.controller.person;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PessoaRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.ContactPersonResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.person.mapper.PersonContactMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/contacts")
@RequiredArgsConstructor
@Tag(name = "Contatos", description = "Operações para o recurso de Contato.")
public class PersonContactController {

  private final PersonContactMapper contactMapper;

  @GetMapping
  @Operation(
      summary = "Busca contatos de pessoas",
      description =
          "Retorna uma lista com todas as pessoas com base nos filtros fornecidos. "
              + "Este endpoint requer 'startDate', 'endDate', e um dos seguintes: 'cpf', 'name', ou 'rg'.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de pessoas com seus contatos.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ContactPersonResponse.class))),
        @ApiResponse(
            responseCode = "400",
            description =
                "A requisição não pôde ser atendida, está sintaticamente"
                    + " incorreta ou viola o esquema.",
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
  public ResponseEntity<List<ContactPersonResponse>> findPersonContacts(PessoaRequest filter) {

    return null;
  }
}
