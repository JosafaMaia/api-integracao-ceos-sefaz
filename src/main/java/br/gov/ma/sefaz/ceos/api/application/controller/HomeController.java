package br.gov.ma.sefaz.ceos.api.application.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Status")
public class HomeController {

  @GetMapping("/status")
  @Operation(summary = "Verifica o status da aplicação", hidden = true)
  public Map<String, String> status() {
    return Map.of("status", "UP", "message", "Aplicação Ceos está no ar.");
  }
}
