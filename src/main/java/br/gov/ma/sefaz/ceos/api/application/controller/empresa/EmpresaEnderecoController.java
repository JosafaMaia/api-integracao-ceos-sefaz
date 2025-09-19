package br.gov.ma.sefaz.ceos.api.application.controller.empresa;

import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response.EnderecoEmpresaResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper.EmpresaEnderecoMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.request.EnderecoRequest;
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
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/addresses/companies")
@Tag(name = "Endereços", description = "Operações para o recurso de Endereço.")
public class EmpresaEnderecoController {

  private final EmpresaService empresaService;
  private final EmpresaEnderecoMapper empresaEnderecoMapper;

  @GetMapping
  @Operation(
      summary = "Busca empresas por endereço",
      description =
          "Retorna uma lista com todas as empresas de um endereço. "
              + "Este endpoint requer pelo menos um destes: street, number, district, municipality, uf, zip_code OU start_date/end_date")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de empresas com seus endereços.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = EnderecoEmpresaResponse.class))),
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
  public ResponseEntity<List<EnderecoEmpresaResponse>> buscarEmpresasPorEndereco(
      EnderecoRequest filter) {

    var enderecoFiltro = empresaEnderecoMapper.enderecoRequestToEnderecoFiltro(filter);

    List<Empresa> empresas = empresaService.buscarEmpresasPorEndereco(enderecoFiltro);

    List<EnderecoEmpresaResponse> response =
        empresas.stream().map(empresaEnderecoMapper::toResponse).toList();

    return ResponseEntity.ok(response);
  }
}
