package org.openmrs.module.mymodule.api.service.impl;

import org.openmrs.api.impl.BaseOpenmrsService;
import org.openmrs.module.mymodule.api.dao.AllergyPatientDao;
import org.openmrs.module.mymodule.api.model.AllergyPatient;
import org.openmrs.module.mymodule.api.service.AllergyPatientService;
import java.util.List;

public class AllergyPatientServiceImpl extends BaseOpenmrsService implements AllergyPatientService {
    
    private AllergyPatientDao dao;
    
    public void setDao(AllergyPatientDao dao) {
        this.dao = dao;
    }

    @Override
    public List<AllergyPatient> getAllPatients() {
        return dao.getAllPatients();
    }

    @Override
    public AllergyPatient getAllergyPatientByUuid(String uuid) {
        return dao.getAllergyPatientByUuid(uuid);
    }

    @Override
    public AllergyPatient saveAllergyPatient(AllergyPatient allergyPatient) {
        return dao.saveAllergyPatient(allergyPatient);
    }

    @Override
    public void updateAllergyPatient(AllergyPatient allergyPatient) {
        dao.updateAllergyPatient(allergyPatient);
    }
}