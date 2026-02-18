package org.openmrs.module.mymodule.api.service;

import java.util.List;
import org.openmrs.api.OpenmrsService;
import org.springframework.transaction.annotation.Transactional;
import org.openmrs.module.mymodule.api.model.AllergyPatient;

public interface AllergyPatientService extends OpenmrsService {

    @Transactional(readOnly = true)
    List<AllergyPatient> getAllPatients();

    @Transactional(readOnly = true)
    AllergyPatient getAllergyPatientByUuid(String uuid);

    @Transactional
    AllergyPatient saveAllergyPatient(AllergyPatient allergyPatient);

    @Transactional
    void updateAllergyPatient(AllergyPatient allergyPatient);
}