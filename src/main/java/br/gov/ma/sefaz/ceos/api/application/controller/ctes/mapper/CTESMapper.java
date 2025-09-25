package br.gov.ma.sefaz.ceos.api.application.controller.ctes.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.ctes.dto.response.CTEResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.request.NFESRequest;
import br.gov.ma.sefaz.ceos.api.domain.entities.CTE;
import br.gov.ma.sefaz.ceos.api.domain.entities.CTEFiltro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CTESMapper {

  @Mapping(source = "request.access_key", target = "chaveAcesso")
  @Mapping(source = "request.start_date", target = "dataInicial")
  @Mapping(source = "request.end_date", target = "dataFinal")
  @Mapping(source = "request.issuer_document", target = "documentoEmissor")
  @Mapping(source = "request.recipient_document", target = "documentoDestinatario")
  @Mapping(source = "request.port", target = "porta")
  @Mapping(source = "page", target = "pagina")
  CTEFiltro toCTEFiltro(NFESRequest request, Integer page);

  @Mapping(source = "chaveAcesso", target = "chaveAcesso")
  @Mapping(source = "numero", target = "numero")
  @Mapping(source = "dataEmissao", target = "dataEmissao")
  @Mapping(source = "razaoSocialEmissor", target = "razaoSocialEmissor")
  @Mapping(source = "documentoEmissor", target = "documentoEmissor")
  @Mapping(source = "municipioEmissor", target = "municipioEmissor")
  @Mapping(source = "ufEmissor", target = "ufEmissor")
  @Mapping(source = "naturezaOperacao", target = "naturezaOperacao")
  @Mapping(source = "valorTotal", target = "valorTotal")
  @Mapping(source = "razaoSocialDestinatario", target = "razaoSocialDestinatario")
  @Mapping(source = "documentoDestinatario", target = "documentoDestinatario")
  @Mapping(source = "municipioDestinatario", target = "municipioDestinatario")
  @Mapping(source = "ufDestinatario", target = "ufDestinatario")
  @Mapping(source = "ip", target = "ip")
  @Mapping(source = "porta", target = "porta")
  CTEResponse toResponse(CTE cte);
}
