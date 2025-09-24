package br.gov.ma.sefaz.ceos.api.application.controller.nfes;

import br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.request.NFESRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.response.NFESResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.response.ProdutoNFEResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.nfes.mapper.NFESMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.NFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.ProdutoNFE;
import br.gov.ma.sefaz.ceos.api.domain.service.NFEService;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/nfes")
@RequiredArgsConstructor
@Tag(name = "NF-e", description = "Operações para o recurso de NF-e.")
public class NFESController {

  private final NFEService nfeService;
  private final NFESMapper nfeMapper;

  @GetMapping
  @Operation(
      summary = "Busca Notas Fiscais Eletrônicas",
      description =
          "Retorna uma lista de NF-es com base nos filtros fornecidos. "
              + "Este endpoint requer pelo menos um dos seguintes filtros: access_key, start_date/end_date, issuer_document, recipient_document, ip e port.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de NF-es.",
            content =
                @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = NFESResponse.class)))),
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
  public ResponseEntity<List<NFESResponse>> buscarNFES(
      @RequestParam() Integer page, NFESRequest request) {

    var filtro = nfeMapper.toNFEFiltro(request, page);

    List<NFE> nfes = nfeService.buscarNFES(filtro);

    List<NFESResponse> response = nfes.stream().map(nfeMapper::toResponse).toList();

    return ResponseEntity.ok(response);
  }

  @GetMapping("/{nfe_access_key}/products")
  @Operation(
      summary = "Lista produtos de uma NF-e",
      description = "Retorna os produtos da NF-e identificada pela chave de acesso informada.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de produtos da NF-e.",
            content =
                @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = ProdutoNFEResponse.class)))),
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
  public ResponseEntity<List<ProdutoNFEResponse>> listarProdutos(
      @PathVariable("nfe_access_key") String nfeAccessKey) {

    List<ProdutoNFE> produtos = nfeService.buscarProdutosPorChave(nfeAccessKey);
    List<ProdutoNFEResponse> response = produtos.stream().map(nfeMapper::toResponse).toList();
    return ResponseEntity.ok(response);
  }
}
