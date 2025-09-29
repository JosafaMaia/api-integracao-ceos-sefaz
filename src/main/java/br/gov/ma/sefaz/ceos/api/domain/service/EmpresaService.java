package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.ContatoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.EmpresaNaoEncontradaException;
import br.gov.ma.sefaz.ceos.api.domain.gateways.EmpresaGateway;
import br.gov.ma.sefaz.ceos.api.domain.validation.FiltroValidator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class EmpresaService {

  private final EmpresaGateway empresaGateway;
  private final ConsolidacaoService consolidacaoService;

  public List<Empresa> buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(EmpresaFiltro empresaFiltro) {

    validarFiltroEmpresa(empresaFiltro);
    var empresas = empresaGateway.buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(empresaFiltro);

    if (CollectionUtils.isEmpty(empresas)) {
      return java.util.Collections.emptyList();
    }

    return (StringUtils.hasText(empresaFiltro.cnpj())
            || StringUtils.hasText(empresaFiltro.registroEstadual()))
        ? List.of(consolidarDadosEmpresariais(empresas))
        : empresas;
  }

  private void validarFiltroEmpresa(EmpresaFiltro empresaFiltro) {
    FiltroValidator.exigirAoMenosUmCampoTexto(
        "É necessário fornecer ao menos um critério de busca: CNPJ, Nome ou Registro Estadual.",
        empresaFiltro.cnpj(),
        empresaFiltro.nome(),
        empresaFiltro.registroEstadual());

    FiltroValidator.validarPeriodoDatasSeInformado(
        empresaFiltro.dataInicial(), empresaFiltro.dataFinal());
  }

  private Empresa consolidarDadosEmpresariais(List<Empresa> empresas) {
    return consolidacaoService.consolidar(
        empresas,
        Empresa::origens,
        (empresaPrincipal, origensUnificadas) ->
            Empresa.builder()
                .dadoEmpresarial(empresaPrincipal.dadoEmpresarial())
                .origens(origensUnificadas)
                .build());
  }

  public Empresa buscarEmpresaPorCNPJ(EmpresaFiltro empresaFiltro) {
    validarFiltroEmpresa(empresaFiltro);
    return empresaGateway
        .buscarEmpresaPorCNPJ(empresaFiltro.cnpj())
        .orElseThrow(
            () ->
                new EmpresaNaoEncontradaException(
                    "Empresa não encontrada para o CNPJ: " + empresaFiltro.cnpj()));
  }

  public List<Empresa> buscarEmpresasPorContato(ContatoFiltro contatoFiltro) {

    FiltroValidator.validarContatoFiltro(contatoFiltro);
    return empresaGateway.buscarEmpresasPorContato(contatoFiltro);
  }

  public List<Empresa> buscarEmpresasPorEndereco(EnderecoFiltro enderecoFiltro) {
    FiltroValidator.validarFiltroEndereco(enderecoFiltro);
    return empresaGateway.buscarEmpresasPorEndereco(enderecoFiltro);
  }
}
