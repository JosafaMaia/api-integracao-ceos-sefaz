package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

@Component
public class ConsolidacaoService {

  /**
   * Consolida uma lista de entidades em uma única, unificando as origens.
   *
   * @param entidades A lista de entidades a serem consolidadas.
   * @param extratorDeOrigens Uma função para extrair a lista de {@link Origem} de uma entidade.
   * @param construtorDeEntidade Uma função que recebe a entidade principal e a lista de origens
   *     unificadas para construir a entidade final.
   * @param <T> O tipo da entidade.
   * @return A entidade consolidada, ou null se a lista de entrada for vazia.
   */
  public <T> T consolidar(
      List<T> entidades,
      Function<T, List<Origem>> extratorDeOrigens,
      BiFunction<T, List<Origem>, T> construtorDeEntidade) {

    if (CollectionUtils.isEmpty(entidades)) {
      return null;
    }

    // Prioriza a entidade que não tem origem "IPVA" para ser a fonte dos dados principais
    T entidadePrincipal =
        entidades.stream()
            .filter(
                entidade -> {
                  List<Origem> origens = extratorDeOrigens.apply(entidade);
                  return origens != null
                      && origens.stream().anyMatch(item -> !item.origem().contains("IPVA"));
                })
            .findFirst()
            .orElse(entidades.get(0));

    // Unifica todas as origens, remove duplicatas e ordena
    List<Origem> origensUnificadas =
        entidades.stream()
            .map(extratorDeOrigens)
            .filter(Objects::nonNull)
            .flatMap(List::stream)
            .distinct()
            .sorted(Comparator.comparing(Origem::origem))
            .collect(Collectors.toList());

    return construtorDeEntidade.apply(entidadePrincipal, origensUnificadas);
  }
}
