package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie;

import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetAddress;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetContact;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetOrigin;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetVehicle;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckCompanyContactCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckEmpresaCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckEmpresaDet;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckEnderecoEmpresaCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.*;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class EmpresaRepository {

  private final JdbcTemplate jdbcTemplate;

  public List<ResultSetPckCompanieConOutput> buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(
      PckCompanieConInput input) {
    var pckEmpresaCon = new PckEmpresaCon(jdbcTemplate);
    var hashMap = pckEmpresaCon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckCompanieConOutput>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }

  public ResultSetPckEmpresaDet buscarEmpresaPorCNPJ(PckEmpresaDetInput input) {
    var pckEmpresaDet = new PckEmpresaDet(jdbcTemplate);
    var hashMap = pckEmpresaDet.executa(input);

    if (hashMap.get("p_erro") != null && hashMap.get("p_erro").equals("S")) {
      return ResultSetPckEmpresaDet.builder().build();
    }

    List<ResultSetDadoEmpresarial> dadosEmpresariais =
        (List<ResultSetDadoEmpresarial>) hashMap.get("p_lista_retorno");

    return ResultSetPckEmpresaDet.builder()
        .dadoEmpresarial(dadosEmpresariais.isEmpty() ? null : dadosEmpresariais.get(0))
        .enderecos(
            (List<ResultSetAddress>)
                hashMap.getOrDefault("p_lista_enderecos", Collections.emptyList()))
        .veiculos(
            (List<ResultSetVehicle>)
                hashMap.getOrDefault("p_lista_veiculos", Collections.emptyList()))
        .origens(
            (List<ResultSetOrigin>)
                hashMap.getOrDefault("p_lista_origens", Collections.emptyList()))
        .contatos(
            (List<ResultSetContact>)
                hashMap.getOrDefault("p_lista_contatos", Collections.emptyList()))
        .build();
  }

  public List<ResultSetPckCompanyContactCon> buscarEmpresasPorContato(
      PckCompanyContactConInput input) {
    var pckCompanyContactCon = new PckCompanyContactCon(jdbcTemplate);
    var hashMap = pckCompanyContactCon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckCompanyContactCon>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }

  public List<ResultSetPckEnderecoEmpresaConOutPut> buscarEmpresasPorEndereco(
      PckEnderecoEmpresaConInput pckEnderecoEmpresaConInput) {
    var pckEnderecoEmpresaCon = new PckEnderecoEmpresaCon(jdbcTemplate);
    var hashMap = pckEnderecoEmpresaCon.executa(pckEnderecoEmpresaConInput);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckEnderecoEmpresaConOutPut>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }
}
