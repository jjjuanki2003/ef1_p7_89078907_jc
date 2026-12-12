package ec.edu.ec.eva_p7_8922_ec.application;

import java.util.List;
import java.util.Optional;

import ec.edu.ec.eva_p7_8922_ec.domain.model.Vehiculo;
import ec.edu.ec.eva_p7_8922_ec.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    VehiculoRepository vehiculoRepository;

    public void crear(Vehiculo vehiculo) {
        vehiculoRepository.crear(vehiculo);

    }

    public Optional<Vehiculo> readByPlaca(String placa) {
        return vehiculoRepository.readByPlaca(placa);
    }

    public List<Vehiculo> readByFilters(String marca, String modelo, Long anioFabricacion, Double precioMaximo) {
        return vehiculoRepository.readByFilters(marca, modelo, anioFabricacion, precioMaximo);
    }

    public Optional<Vehiculo> readByPrecioMayor(Double precio) {
        return vehiculoRepository.readByPrecioMayor(precio);
    }

    public Optional<Vehiculo> read(Integer id) {
        return vehiculoRepository.read(id);
    }

    public void update(Vehiculo vehiculo) {
        vehiculoRepository.update(vehiculo);
    }

    public void delete(Integer id) {
        vehiculoRepository.delete(id);
    }

}
