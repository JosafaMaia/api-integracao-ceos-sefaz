package br.gov.ma.sefaz.ceos.api.application.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

  @GetMapping("/")
  public String home() {
    return "Bem-vindo à API! Aplicação Ceos está no ar.";
  }
}
