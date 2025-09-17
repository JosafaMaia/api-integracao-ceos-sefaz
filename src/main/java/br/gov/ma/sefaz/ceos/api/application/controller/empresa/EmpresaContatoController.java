package br.gov.ma.sefaz.ceos.api.application.controller.empresa;

import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response.ContatoEmpresaResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper.ContatoEmpresaMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.service.EmpresaService;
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
@RequestMapping("/v1/contacts/companies")
@RequiredArgsConstructor
@Tag(name = "Contatos", description = "Operações para o recurso de Contato.")
public class EmpresaContatoController {

  private final EmpresaService empresaService;
  private final ContatoEmpresaMapper contatoEmpresaMapper;

  @GetMapping
  @Operation(
      summary = "Busca as empresas de um contato",
      description =
          "Retorna uma lista com todas as empresas de um contato. "
              + "Este endpoint requer 'contact'.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de empresas com seus contatos.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ContatoEmpresaResponse.class))),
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
  public ResponseEntity<List<ContatoEmpresaResponse>> findCompanyContacts(
      @RequestParam() Integer page, @RequestParam() String contact) {

    var contatoFiltro = contatoEmpresaMapper.toContatoFiltro(contact, page);
    List<Empresa> foundEmpresas = empresaService.buscarEmpresasPorContato(contatoFiltro);

    List<ContatoEmpresaResponse> response =
        foundEmpresas.stream().map(contatoEmpresaMapper::toResponse).collect(Collectors.toList());

    return ResponseEntity.ok(response);
  }
}
