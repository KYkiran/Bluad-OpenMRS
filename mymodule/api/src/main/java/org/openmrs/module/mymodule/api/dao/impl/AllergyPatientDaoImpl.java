package org.openmrs.module.mymodule.api.dao.impl;

import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.openmrs.module.mymodule.api.dao.AllergyPatientDao;
import org.openmrs.module.mymodule.api.model.AllergyPatient;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository("mymodule.AllergyPatientDao")
public class AllergyPatientDaoImpl implements AllergyPatientDao {
    
    private SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    @Transactional
    public AllergyPatient saveAllergyPatient(AllergyPatient allergyPatient) {
        sessionFactory.getCurrentSession().saveOrUpdate(allergyPatient);
        return allergyPatient;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<AllergyPatient> getAllPatients() {
        return sessionFactory.getCurrentSession().createCriteria(AllergyPatient.class).list();
    }

    @Override
    @Transactional(readOnly = true)
    public AllergyPatient getAllergyPatientByUuid(String uuid) {
        return (AllergyPatient) sessionFactory.getCurrentSession()
                .createCriteria(AllergyPatient.class)
                .add(Restrictions.eq("uuid", uuid))
                .uniqueResult();
    }

    @Override
    @Transactional
    public void updateAllergyPatient(AllergyPatient allergyPatient) {
        sessionFactory.getCurrentSession().update(allergyPatient);
    }
}