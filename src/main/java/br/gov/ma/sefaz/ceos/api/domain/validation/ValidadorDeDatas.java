package br.gov.ma.sefaz.ceos.api.domain.validation;

import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public final class ValidadorDeDatas {

  private static final int INTERVALO_MAXIMO_MESES = 6;

  private ValidadorDeDatas() {}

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
