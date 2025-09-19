package br.gov.ma.sefaz.ceos.api.application.controller.pessoa;

import br.gov.ma.sefaz.ceos.api.application.controller.pessoa.dto.response.EnderecoPessoaResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.pessoa.mapper.EnderecoPessoaMapper;
import br.gov.ma.sefaz.ceos.api.application.dto.request.EnderecoRequest;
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
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/addresses/persons")
@Tag(name = "Endereços", description = "Operações para o recurso de Endereço.")
public class EnderecoPessoaController {

  private final PessoaService pessoaService;
  private final EnderecoPessoaMapper enderecoPessoaMapper;

  @GetMapping
  @Operation(
      summary = "Busca contatos de pessoas",
      description =
          "Retorna uma lista com todas as pessoas de um contato. "
              + "Este endpoint requer pelo menos um destes: street, number, district, municipality, uf, zip_code OU start_date/end_date")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "200",
            description = "Lista de pessoas com seus contatos.",
            content =
                @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = EnderecoPessoaResponse.class))),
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
  public ResponseEntity<List<EnderecoPessoaResponse>> buscarPessoasPorEndereco(
      EnderecoRequest filter) {

    var enderecoFiltro = enderecoPessoaMapper.enderecoRequestToEnderecoFiltro(filter);

    List<Pessoa> pessoas = pessoaService.buscarPessoasPorEndereco(enderecoFiltro);

    List<EnderecoPessoaResponse> response =
        pessoas.stream().map(enderecoPessoaMapper::toResponse).toList();

    return ResponseEntity.ok(response);
  }
}
