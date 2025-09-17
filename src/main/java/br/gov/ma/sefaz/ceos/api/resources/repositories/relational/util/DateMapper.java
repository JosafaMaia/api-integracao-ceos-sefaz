package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util;

import java.time.LocalDate;
import org.mapstruct.Mapper;

/**
 * Mapper utilitário para conversões comuns de data.
 * Este componente pode ser reutilizado por outros mappers do MapStruct
 * através da anotação `@Mapper(uses = DateMapper.class)`.
 */
@Mapper(componentModel = "spring")
public interface DateMapper {

  default LocalDate stringToLocalDate(String dateTime) {
    if (dateTime == null || dateTime.isBlank()) {
      return null;
    }

    if (dateTime.length() >= 10) {

      return LocalDate.parse(dateTime.substring(0, 10));
    }
    return null;
  }
}