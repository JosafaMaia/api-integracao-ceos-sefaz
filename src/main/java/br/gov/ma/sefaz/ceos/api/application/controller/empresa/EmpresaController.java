package br.gov.ma.sefaz.ceos.api.application.controller.empresa;

import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.request.EmpresaRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response.EmpresaResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper.EmpresaMapper;
import br.gov.ma.sefaz.ceos.api.domain.service.EmpresaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/companies")
@RequiredArgsConstructor
@Tag(name = "Empresas", description = "Operações para o recurso de Empresa.")
public class EmpresaController {

  private final EmpresaMapper empresaMapper;
  private final EmpresaService empresaService;

  @GetMapping
  public ResponseEntity<List<EmpresaResponse>> searchCompanie(EmpresaRequest empresaRequest) {
    var companieFiltro = empresaMapper.companieRequestToCompanieFiltro(empresaRequest);

    empresaService.searchCompanieByNameCnpjOrStateRegistration(companieFiltro);
    return null;
  }
}
