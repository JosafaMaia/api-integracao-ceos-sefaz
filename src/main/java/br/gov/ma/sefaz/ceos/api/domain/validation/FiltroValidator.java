package br.gov.ma.sefaz.ceos.api.domain.validation;

import br.gov.ma.sefaz.ceos.api.domain.ContatoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import org.springframework.util.StringUtils;

public final class FiltroValidator {
  private static final int INTERVALO_MAXIMO_MESES = 6;

  private FiltroValidator() {}

  public static void exigirAoMenosUmCampoTexto(String mensagemErro, String... valores) {
    boolean nenhumPreenchido = Arrays.stream(valores).noneMatch(StringUtils::hasText);
    if (nenhumPreenchido) {
      throw new FiltroInvalidoException(mensagemErro);
    }
  }

  public static void validarPeriodoDatasSeInformado(LocalDate dataInicial, LocalDate dataFinal) {
    boolean possuiFiltroDeData = dataInicial != null && dataFinal != null;
    if (possuiFiltroDeData) {
      validarPeriodoDeDatas(dataInicial, dataFinal);
    }
  }

  public static void validarContatoFiltro(ContatoFiltro contatoFiltro) {
    if (!StringUtils.hasText(contatoFiltro.contato()) || contatoFiltro.pagina() == null) {
      throw new FiltroInvalidoException(
          "É necessário fornecer os seguintes parâmetros: contato e pagina.");
    }
  }

  public static void validarPeriodoDeDatas(LocalDate dataInicial, LocalDate dataFinal) {
    if (dataInicial.isAfter(dataFinal)) {
      throw new FiltroInvalidoException("A data inicial não pode ser posterior à data final.");
    }

    if (ChronoUnit.MONTHS.between(dataInicial, dataFinal) > INTERVALO_MAXIMO_MESES) {
      throw new FiltroInvalidoException(
          "O intervalo entre as datas não pode ser superior a "
              + INTERVALO_MAXIMO_MESES
              + " meses.");
    }
  }
}
