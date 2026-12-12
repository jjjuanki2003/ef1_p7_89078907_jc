package ec.edu.ec.eva_p7_8922_ec.infraestructure.persistence.repository;

import ec.edu.ec.eva_p7_8922_ec.domain.model.Auditoria;
import ec.edu.ec.eva_p7_8922_ec.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void crear(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
        System.out.println(auditoria.toString());    
    }

    
}
