package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ResultSetPckPersonDet {
    List<ResultSetAddress> addressList;
    List<ResultSetVehicle> vehicleList;
    List<ResultSetContact> contactList;
    List<ResultSetOrigin> originList;
    List<ResultSetPersonIntegrated> personIntegratedList;
}
