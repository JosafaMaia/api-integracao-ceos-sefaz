package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetAddress;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetContact;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetOrigin;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetVehicle;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckPersonDet {
  List<ResultSetAddress> enderecos;
  List<ResultSetVehicle> veiculos;
  List<ResultSetContact> contatos;
  List<ResultSetOrigin> origens;
  ResultSetPersonIntegrated dadoPessoal;
}
