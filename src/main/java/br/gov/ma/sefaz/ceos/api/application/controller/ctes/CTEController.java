package br.gov.ma.sefaz.ceos.api.application.controller.ctes;

import br.gov.ma.sefaz.ceos.api.application.controller.ctes.dto.response.CTEResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.ctes.mapper.CTESMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.request.NFESRequest;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.CTE;
import br.gov.ma.sefaz.ceos.api.domain.service.CTEService;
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
@RequestMapping("/v1/ctes")
@RequiredArgsConstructor
@Tag(name = "CT-e", description = "Operações para o recurso de CT-e.")
public class CTEController {

  private final CTEService cteService;
  private final CTESMapper cteMapper;

  @GetMapping
  @Operation(
      summary = "Busca Conhecimentos de Transporte Eletrônicos",
      description =
          "Retorna uma lista de CT-es com base nos filtros fornecidos. "
              + "Este endpoint requer pelo menos um dos seguintes filtros: access_key, start_date/end_date, issuer_document, recipient_document, ip e port.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de CT-es.",
            content =
                @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = CTEResponse.class)))),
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
  public ResponseEntity<List<CTEResponse>> buscarCTES(
      @RequestParam() Integer page, NFESRequest request) {

    var filtro = cteMapper.toCTEFiltro(request, page);

    List<CTE> ctes = cteService.buscarCTES(filtro);

    List<CTEResponse> response = ctes.stream().map(cteMapper::toResponse).toList();

    return ResponseEntity.ok(response);
  }
}
