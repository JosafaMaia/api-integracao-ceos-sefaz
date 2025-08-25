package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckPersonDet {
  List<ResultSetAddress> enderecos;
  List<ResultSetVehicle> veiculos;
  List<ResultSetContact> contatos;
  List<ResultSetOrigin> originList;
  List<ResultSetPersonIntegrated> personIntegratedList;
}
