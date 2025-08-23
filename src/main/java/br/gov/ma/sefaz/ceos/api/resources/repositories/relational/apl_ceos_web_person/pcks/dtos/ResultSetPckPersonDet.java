package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckPersonDet {
  List<ResultSetAddress> addressList;
  List<ResultSetVehicle> veiculos;
  List<ResultSetContact> contactList;
  List<ResultSetOrigin> originList;
  List<ResultSetPersonIntegrated> personIntegratedList;
}
