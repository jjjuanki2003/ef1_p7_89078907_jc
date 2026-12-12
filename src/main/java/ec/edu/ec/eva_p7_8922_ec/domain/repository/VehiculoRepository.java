package ec.edu.ec.eva_p7_8922_ec.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.ec.eva_p7_8922_ec.domain.model.Vehiculo;

public interface VehiculoRepository {

    public void crear(Vehiculo vehiculo);

    public Optional<Vehiculo> read(Integer id);

    public Optional<Vehiculo> readByPlaca(String placa);

    public Optional<Vehiculo> readByPrecioMayor(Double precio);

    public List<Vehiculo> readByFilters(String marca, String modelo, Long anioFabricacion, Double precioMaximo);

    public void update(Vehiculo vehiculo);

    public void delete(Integer id);



}
