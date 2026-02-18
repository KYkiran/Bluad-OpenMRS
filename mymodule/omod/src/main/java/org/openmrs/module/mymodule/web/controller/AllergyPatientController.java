package org.openmrs.module.mymodule.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.openmrs.api.context.Context;
import org.openmrs.Patient;
import org.openmrs.module.mymodule.api.model.AllergyPatient;
import org.openmrs.module.mymodule.api.service.AllergyPatientService;
import org.openmrs.module.webservices.rest.web.v1_0.controller.BaseRestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

@Controller
@RequestMapping("/rest/v1/mymodule/allergypatient")
public class AllergyPatientController extends BaseRestController {

    @RequestMapping(method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<List<Map<String, Object>>> getAll() {
        List<AllergyPatient> list = Context.getService(AllergyPatientService.class).getAllPatients();
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (AllergyPatient ap : list) {
            result.add(simplifyAllergy(ap));
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @RequestMapping(value = "/{uuid}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Object> getByUuid(@PathVariable("uuid") String uuid) {
        AllergyPatient patient = Context.getService(AllergyPatientService.class).getAllergyPatientByUuid(uuid);
        
        if (patient == null) {
            return new ResponseEntity<>("Allergy record not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(simplifyAllergy(patient), HttpStatus.OK);
    }

    @RequestMapping(method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Object> create(@RequestBody Map<String, Object> payload) {
        try {
            // 1. Get the input (UUID or ID)
            String patientInput = (String) payload.get("patientUuid"); 
            // ^ Note: You might want to rename this key to 'patientId' in your JSON later for clarity

            if (patientInput == null || patientInput.trim().isEmpty()) {
                return new ResponseEntity<>("Error: 'patientUuid' (or Identifier) is required.", HttpStatus.BAD_REQUEST);
            }

            // 2. Try to find Patient by UUID first
            Patient patient = Context.getPatientService().getPatientByUuid(patientInput);

            // 3. If NOT found by UUID, try by Identifier (e.g., "123")
            if (patient == null) {
                // getPatients returns a List because identifiers might not be unique in some configs
                List<Patient> patientsById = Context.getPatientService().getPatients(null, patientInput, null, true);
                
                if (patientsById != null && !patientsById.isEmpty()) {
                    // We assume the first match is the correct one
                    patient = patientsById.get(0);
                }
            }

            // 4. Final check
            if (patient == null) {
                return new ResponseEntity<>("Error: No patient found with UUID or Identifier: " + patientInput, HttpStatus.BAD_REQUEST);
            }

            // 5. Proceed with saving the allergy...
            AllergyPatient ap = new AllergyPatient();
            ap.setPatient(patient);
            ap.setAllergyName((String) payload.get("allergyName"));
            ap.setSeverity((String) payload.get("severity"));
            ap.setReaction((String) payload.get("reaction"));
            
            // Handle Date
            if (payload.get("dateRecorded") instanceof Long) {
                ap.setDateRecorded(new Date((Long) payload.get("dateRecorded")));
            } else {
                ap.setDateRecorded(new Date());
            }

            AllergyPatient saved = Context.getService(AllergyPatientService.class).saveAllergyPatient(ap);
            return new ResponseEntity<>(simplifyAllergy(saved), HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>("Server Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @RequestMapping(value = "/{uuid}", method = RequestMethod.PUT)
    @ResponseBody
    public ResponseEntity<Object> update(@PathVariable("uuid") String uuid, @RequestBody Map<String, Object> payload) {
        AllergyPatient existing = Context.getService(AllergyPatientService.class).getAllergyPatientByUuid(uuid);
        if (existing == null) {
            return new ResponseEntity<>("Allergy record not found", HttpStatus.NOT_FOUND);
        }

        try {
            // Update fields if present in payload
            if (payload.containsKey("allergyName")) {
                existing.setAllergyName((String) payload.get("allergyName"));
            }
            if (payload.containsKey("severity")) {
                existing.setSeverity((String) payload.get("severity"));
            }
            if (payload.containsKey("reaction")) {
                existing.setReaction((String) payload.get("reaction"));
            }
            
            // Handle Date
            if (payload.get("dateRecorded") instanceof Long) {
                existing.setDateRecorded(new Date((Long) payload.get("dateRecorded")));
            }

            AllergyPatient updated = Context.getService(AllergyPatientService.class).saveAllergyPatient(existing);
            return new ResponseEntity<>(simplifyAllergy(updated), HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>("Server Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // --- Helper to convert Object to Map (DTO) ---
    private Map<String, Object> simplifyAllergy(AllergyPatient ap) {
        Map<String, Object> map = new HashMap<>();
        map.put("uuid", ap.getUuid());
        
        // Extract Patient Name safely
        if (ap.getPatient() != null) {
            map.put("patientName", ap.getPatient().getPersonName().getFullName());
            map.put("patientUuid", ap.getPatient().getUuid());
        }
        
        map.put("allergyName", ap.getAllergyName());
        map.put("severity", ap.getSeverity());
        map.put("reaction", ap.getReaction());
        map.put("dateRecorded", ap.getDateRecorded());
        map.put("dateCreated", ap.getDateCreated());
        
        if (ap.getCreator() != null) {
            map.put("creator", ap.getCreator().getDisplayString());
        }
        
        return map;
    }
}