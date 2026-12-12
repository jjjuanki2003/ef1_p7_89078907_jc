package ec.edu.ec.eva_p7_8922_ec.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.ec.eva_p7_8922_ec.domain.model.Vehiculo;
import ec.edu.ec.eva_p7_8922_ec.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository{

    @Inject
    EntityManager entityManager;


    @Override
    public void crear(Vehiculo vehiculo) {
        
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Optional<Vehiculo> read(Integer id) {
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void delete(Integer id) {
        read(id).ifPresent(entityManager::remove);
    }

    @Override
    public Optional<Vehiculo> readByPlaca(String placa) {
        
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);
        query.setParameter("placa", placa);
        
        Vehiculo vehiculo = null; 

        if(!query.getResultList().isEmpty()) vehiculo = query.getResultList().get(0);

        return Optional.ofNullable(vehiculo);
    
    }


    @Override
    public List<Vehiculo> readByFilters(String marca, String modelo, Long anioFabricacion, Double precioMaximo) {
      
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> myQuery = myBuilder.createQuery(Vehiculo.class);
        Root<Vehiculo> tabla = myQuery.from(Vehiculo.class);

        List<Predicate> condiciones = new ArrayList<>();
        if(marca != null) {
            Predicate condicionMarca = myBuilder.equal(tabla.get("marca"), marca);
            condiciones.add(condicionMarca);
        }
        if(modelo != null) {
            Predicate condicionModelo = myBuilder.like(tabla.get("marca"),"%" + marca + "%");
            condiciones.add(condicionModelo);
        }
        if(anioFabricacion != null) {
            Predicate condicionAnioFabricacion= myBuilder.greaterThanOrEqualTo(tabla.get("anioFabricacion"), anioFabricacion);
            condiciones.add(condicionAnioFabricacion);
        }
        if(precioMaximo!= null) {
            Predicate condicionPrecioMaximo= myBuilder.lessThanOrEqualTo(tabla.get("precio"), precioMaximo);
            condiciones.add(condicionPrecioMaximo);
        }
        //if(marca == null && modelo == null && anioFabricacion == null && precioMaximo == null) 
        myQuery.select(tabla).where(condiciones);

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(myQuery);

        return query.getResultList();
    }

    @Override
    public Optional<Vehiculo> readByPrecioMayor(Double precio) {
        
        Query query = this.entityManager.createNativeQuery("SELECT v FROM vehiculos v WHERE v.vehiculo_precio = :precio", Vehiculo.class);
        query.setParameter("vehiculo_precio", precio);
        Vehiculo vehiculo = null;   
        if(!query.getResultList().isEmpty()) {
            vehiculo = (Vehiculo) query.getResultList().get(0);
        }
        return Optional.ofNullable(vehiculo);
    
    } 
   



    

}
