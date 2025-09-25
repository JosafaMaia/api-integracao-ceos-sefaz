package br.gov.ma.sefaz.ceos.api.application.controller.mdfes.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.mdfes.dto.response.MDFEResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.request.NFESRequest;
import br.gov.ma.sefaz.ceos.api.domain.entities.MDFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.MDFEFiltro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MDFESMapper {

  @Mapping(source = "request.access_key", target = "chaveAcesso")
  @Mapping(source = "request.start_date", target = "dataInicial")
  @Mapping(source = "request.end_date", target = "dataFinal")
  @Mapping(source = "request.issuer_document", target = "documentoEmissor")
  @Mapping(source = "request.recipient_document", target = "documentoDestinatario")
  @Mapping(source = "request.port", target = "porta")
  @Mapping(source = "page", target = "pagina")
  MDFEFiltro toMDFEFiltro(NFESRequest request, Integer page);

  @Mapping(source = "chaveAcesso", target = "access_key")
  @Mapping(source = "numero", target = "number")
  @Mapping(source = "serie", target = "serie")
  @Mapping(source = "dataEmissao", target = "issue_date")
  @Mapping(source = "razaoSocialEmissor", target = "issuer_corporate_name")
  @Mapping(source = "documentoEmissor", target = "issuer_document")
  @Mapping(source = "municipioEmissor", target = "issuer_municipality")
  @Mapping(source = "ip", target = "ip")
  @Mapping(source = "porta", target = "port")
  MDFEResponse toResponse(MDFE mdfe);
}
