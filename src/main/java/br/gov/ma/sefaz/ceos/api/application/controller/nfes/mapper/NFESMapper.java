package br.gov.ma.sefaz.ceos.api.application.controller.nfes.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.request.NFESRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.response.NFESResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.response.ProdutoNFEResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.NFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.NFEFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.ProdutoNFE;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NFESMapper {

  @Mapping(source = "request.access_key", target = "chaveAcesso")
  @Mapping(source = "request.start_date", target = "dataInicial")
  @Mapping(source = "request.end_date", target = "dataFinal")
  @Mapping(source = "request.issuer_document", target = "documentoEmissor")
  @Mapping(source = "request.recipient_document", target = "documentoDestinatario")
  @Mapping(source = "request.port", target = "porta")
  @Mapping(source = "page", target = "pagina")
  NFEFiltro toNFEFiltro(NFESRequest request, Integer page);

  @Mapping(source = "chaveAcesso", target = "accessKey")
  @Mapping(source = "numero", target = "number")
  @Mapping(source = "dataEmissao", target = "issueDate")
  @Mapping(source = "razaoSocialEmissor", target = "issuerCorporateName")
  @Mapping(source = "documentoEmissor", target = "issuerDocument")
  @Mapping(source = "municipioEmissor", target = "issuerMunicipality")
  @Mapping(source = "ufEmissor", target = "issuerUf")
  @Mapping(source = "tipoOperacao", target = "operationType")
  @Mapping(source = "naturezaOperacao", target = "operationNature")
  @Mapping(source = "valorTotal", target = "totalValue")
  @Mapping(source = "razaoSocialDestinatario", target = "recipientCorporateName")
  @Mapping(source = "documentoDestinatario", target = "recipientDocument")
  @Mapping(source = "municipioDestinatario", target = "recipientMunicipality")
  @Mapping(source = "ufDestinatario", target = "recipientUf")
  @Mapping(source = "porta", target = "port")
  NFESResponse toResponse(NFE nfe);

  ProdutoNFEResponse toResponse(ProdutoNFE produto);
}
