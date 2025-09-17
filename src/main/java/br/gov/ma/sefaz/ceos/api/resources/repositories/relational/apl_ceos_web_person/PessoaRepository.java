package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person;

import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetAddress;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetContact;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetOrigin;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetVehicle;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.PckEnderecoPessoaCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.PckPersonCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.PckPersonContactCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.PckPersonDet;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.*;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PessoaRepository {
  private final JdbcTemplate jdbcTemplate;

  @SuppressWarnings("unchecked")
  public List<ResultSetPckPersonConOutput> buscarPessoasPorCpfOuNomeOuRg(PckPersonConInput input) {
    var pckPersonCon = new PckPersonCon(jdbcTemplate);
    var hashMap = pckPersonCon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckPersonConOutput>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }

  @SuppressWarnings("unchecked")
  public ResultSetPckPersonDet buscarPessoasPorCPF(PckPersonDetInput input) {
    ResultSetPckPersonDet retorno = new ResultSetPckPersonDet();
    var pckPersonDet = new PckPersonDet(jdbcTemplate);
    var hashMap = pckPersonDet.executa(input);

    if (!hashMap.get("p_erro").equals("S")) {
      retorno.setEnderecos((List<ResultSetAddress>) hashMap.get("p_lista_enderecos"));
      retorno.setVeiculos((List<ResultSetVehicle>) hashMap.get("p_lista_veiculos"));
      retorno.setOrigens((List<ResultSetOrigin>) hashMap.get("p_lista_origens"));
      retorno.setContatos((List<ResultSetContact>) hashMap.get("p_lista_contatos"));

      List<ResultSetPersonIntegrated> personList =
          (List<ResultSetPersonIntegrated>) hashMap.get("p_lista_retorno");
      if (personList != null && !personList.isEmpty()) {
        retorno.setDadoPessoal(personList.get(0));
      }
    }

    return retorno;
  }

  @SuppressWarnings("unchecked")
  public List<ResultSetPckPersonContactCon> buscarPessoasPorContato(
      PckPersonContactConInput input) {
    var pckPersonContactCon = new PckPersonContactCon(jdbcTemplate);
    var hashMap = pckPersonContactCon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckPersonContactCon>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }

  @SuppressWarnings("unchecked")
  public List<ResultSetPckEnderecoPessoaConOutPut> buscarPessoasPorEndereco(
      PckEnderecoPessoaConInput pckEnderecoPessoaConInput) {
    var pckEnderecoPessoaCon = new PckEnderecoPessoaCon(jdbcTemplate);
    var hashMap = pckEnderecoPessoaCon.executa(pckEnderecoPessoaConInput);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckEnderecoPessoaConOutPut>) hashMap.get("p_lista_retorno");
    }
    // Retornar uma lista vazia em vez de nulo para evitar NullPointerException
    return Collections.emptyList();
  }
}
