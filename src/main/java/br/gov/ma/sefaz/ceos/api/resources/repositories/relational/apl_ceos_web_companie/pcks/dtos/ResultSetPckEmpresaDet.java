package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetAddress;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetContact;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetOrigin;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetVehicle;
import java.util.List;
import lombok.Builder;

@Builder
public record ResultSetPckEmpresaDet(
    List<ResultSetAddress> enderecos,
    List<ResultSetVehicle> veiculos,
    List<ResultSetContact> contatos,
    List<ResultSetOrigin> origens,
    ResultSetDadoEmpresarial dadoEmpresarial) {}
