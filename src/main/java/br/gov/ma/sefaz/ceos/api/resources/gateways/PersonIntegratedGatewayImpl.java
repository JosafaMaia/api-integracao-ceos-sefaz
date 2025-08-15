package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.PersonIntegrated;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonIntegratedGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.mapper.PersonIntegratedPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.ResultSetPckPersonDet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PersonIntegratedGatewayImpl implements PersonIntegratedGateway {

    private final PersonRepository personRepository;
    private final PersonIntegratedPersistenceMapper personIntegratedPersistenceMapper;

    @Override
    public PersonIntegrated getPersonDataByCPF(PersonIntegrated person) {
        var input = personIntegratedPersistenceMapper.personToPckPersonDetInput(person);

        ResultSetPckPersonDet retorno = personRepository.searchPersonByCpf(input);

        if (retorno == null) {
            return null;
        }

        var pckPersonDetOutput = personIntegratedPersistenceMapper.resultSetToPckPersonDetOutput(retorno);

        if (pckPersonDetOutput == null) {
            return null;
        }

        return personIntegratedPersistenceMapper.pckPersonDetOutputToPersonIntegrated(pckPersonDetOutput);
    }
}
