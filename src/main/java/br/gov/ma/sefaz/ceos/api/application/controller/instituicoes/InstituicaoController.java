package br.gov.ma.sefaz.ceos.api.application.controller.instituicoes;

import br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.dto.request.InstituicaoRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.dto.response.InstituicaoResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.mapper.InstituicaoMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Instituicao;
import br.gov.ma.sefaz.ceos.api.domain.service.InstituicaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/institutions")
@RequiredArgsConstructor
@Tag(name = "Instituições", description = "Operações para o recurso de Instituições.")
public class InstituicaoController {

  private final InstituicaoService instituicaoService;
  private final InstituicaoMapper institutionsMapper;

  @GetMapping
  @Operation(
      summary = "Busca Instituições",
      description =
          "Retorna uma lista de Instituições com base em um único filtro fornecido. "
              + "Este endpoint requer exatamente um dos seguintes filtros: uf, municipality, name ou cnpj.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de Instituições.",
            content =
                @Content(
                    mediaType = "application/json",
                    array =
                        @ArraySchema(
                            schema = @Schema(implementation = InstituicaoResponse.class)))),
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
  public ResponseEntity<List<InstituicaoResponse>> buscarInstituicoes(
      @RequestParam(required = false) Integer page, InstituicaoRequest request) {

    var filtro = institutionsMapper.toFiltro(request, page);

    List<Instituicao> instituicoes = instituicaoService.buscarInstituicoes(filtro);

    List<InstituicaoResponse> response =
        instituicoes.stream().map(institutionsMapper::toResponse).toList();

    return ResponseEntity.ok(response);
  }
}
