package br.gov.ma.sefaz.ceos.api.application.controller.pessoa;

import br.gov.ma.sefaz.ceos.api.application.controller.pessoa.dto.response.ContatoPessoaResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.pessoa.mapper.ContatoPessoaMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.service.PessoaService;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/contacts/persons")
@RequiredArgsConstructor
@Tag(name = "Contatos", description = "Operações para o recurso de Contato.")
public class PessoaContatoController {

  private final PessoaService pessoaService;
  private final ContatoPessoaMapper contatoPessoaMapper;

  @GetMapping
  @Operation(
      summary = "Busca as pessoas de um contato",
      description =
          "Retorna uma lista com todas as pessoas de um contato. "
              + "Este endpoint requer 'contact'.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de pessoas com seus contatos.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ContatoPessoaResponse.class))),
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
  public ResponseEntity<List<ContatoPessoaResponse>> findPersonContacts(
      @RequestParam() Integer page, @RequestParam() String contact) {

    var contatoFiltro = contatoPessoaMapper.toContatoFiltro(contact, page);
    List<Pessoa> foundPessoas = pessoaService.buscarPessoasPorContato(contatoFiltro);

    List<ContatoPessoaResponse> response =
        foundPessoas.stream().map(contatoPessoaMapper::toResponse).collect(Collectors.toList());

    return ResponseEntity.ok(response);
  }
}
