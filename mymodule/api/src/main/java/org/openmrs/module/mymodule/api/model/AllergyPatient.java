package org.openmrs.module.mymodule.api.model;

import java.util.Date;
import org.openmrs.BaseOpenmrsData;
import org.openmrs.Patient;

public class AllergyPatient extends BaseOpenmrsData {
    
    private Integer patientAllergyId;
    private Patient patient; // Linked to the core Patient table
    private String allergyName;
    private String severity;
    private String reaction;
    private Date dateRecorded;

    // --- ID Mapping ---
    @Override
    public Integer getId() {
        return getPatientAllergyId();
    }

    @Override
    public void setId(Integer id) {
        setPatientAllergyId(id);
    }

    // --- Getters & Setters ---
    public Integer getPatientAllergyId() {
        return patientAllergyId;
    }

    public void setPatientAllergyId(Integer patientAllergyId) {
        this.patientAllergyId = patientAllergyId;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getAllergyName() {
        return allergyName;
    }

    public void setAllergyName(String allergyName) {
        this.allergyName = allergyName;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getReaction() {
        return reaction;
    }

    public void setReaction(String reaction) {
        this.reaction = reaction;
    }

    public Date getDateRecorded() {
        return dateRecorded;
    }

    public void setDateRecorded(Date dateRecorded) {
        this.dateRecorded = dateRecorded;
    }
}