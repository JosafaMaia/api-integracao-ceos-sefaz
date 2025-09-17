package br.gov.ma.sefaz.ceos.api.application.controller.empresa;

import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.request.EmpresaRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response.EmpresaIntegradaResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response.EmpresaResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper.EmpresaIntegradaMapper;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper.EmpresaMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.service.EmpresaService;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/companies")
@RequiredArgsConstructor
@Tag(name = "Empresas", description = "Operações para o recurso de Empresa.")
public class EmpresaController {

  private final EmpresaMapper empresaMapper;
  private final EmpresaService empresaService;
  private final EmpresaIntegradaMapper empresaIntegradaMapper;

  @GetMapping
  @Operation(
      summary = "Busca empresas",
      description =
          "Retorna uma lista com todas as empresas com base nos filtros fornecidos. "
              + "Este endpoint requer um dos seguintes: 'cnpj', 'name', ou 'state_registration'.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de empresas.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = EmpresaResponse.class))),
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
  public ResponseEntity<List<EmpresaResponse>> buscarEmpresasPorFiltros(
      EmpresaRequest empresaRequest) {
    var empresaFiltro = empresaMapper.toEmpresaFiltro(empresaRequest);
    var empresas = empresaService.buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(empresaFiltro);
    var response = empresas.stream().map(empresaMapper::toResponse).toList();
    return ResponseEntity.ok(response);
  }

  @GetMapping("/{company_document}")
  @Operation(
      summary = "Busca dados de uma empresa através do CNPJ",
      description =
          "Retorna lista de endereços e veículos, contatos, origem e dados da empresa a partir do CNPJ. "
              + "Este endpoint requer 'cnpj'.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Dados empresariais.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = EmpresaIntegradaResponse.class))),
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
  public ResponseEntity<EmpresaIntegradaResponse> buscarEmpresaPorCNPJ(
      @PathVariable String company_document) {

    var empresaFiltro = EmpresaFiltro.builder().cnpj(company_document).build();
    var empresa = empresaService.buscarEmpresaPorCNPJ(empresaFiltro);

    EmpresaIntegradaResponse response = empresaIntegradaMapper.toResponse(empresa);

    return ResponseEntity.ok(response);
  }
}
