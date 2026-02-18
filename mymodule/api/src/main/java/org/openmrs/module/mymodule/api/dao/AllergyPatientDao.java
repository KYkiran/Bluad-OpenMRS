package org.openmrs.module.mymodule.api.dao;

import java.util.List;
import org.openmrs.module.mymodule.api.model.AllergyPatient;

public interface AllergyPatientDao {
    
    List<AllergyPatient> getAllPatients();
    
    AllergyPatient getAllergyPatientByUuid(String uuid);
    
    // Changed return type to AllergyPatient
    AllergyPatient saveAllergyPatient(AllergyPatient allergyPatient);
    
    void updateAllergyPatient(AllergyPatient allergyPatient);
}