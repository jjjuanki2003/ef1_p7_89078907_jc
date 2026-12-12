package ec.edu.ec.eva_p7_8922_ec;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.ec.eva_p7_8922_ec.application.VehiculoService;
import ec.edu.ec.eva_p7_8922_ec.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main implements QuarkusApplication {

    @Inject
    VehiculoService vehiculoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca("abc-123");
        vehiculo.setMarca("toyota");
        vehiculo.setPrecio(17.500);
        vehiculo.setAnioFabricacion(2025L);
        vehiculo.setFechaRegistro(LocalDateTime.now());

        Vehiculo vehiculo2 = new Vehiculo();
        vehiculo2.setPlaca("abc-125");
        vehiculo2.setMarca("chevrolet");
        vehiculo2.setPrecio(18.500);
        vehiculo2.setAnioFabricacion(2012L);
        vehiculo2.setFechaRegistro(LocalDateTime.now());
    
        Optional<Vehiculo> vehiculo1 = this.vehiculoService.readByPlaca("abc-123"); 
        if(vehiculo1.isPresent()) {
            System.out.println("existe: " + vehiculo1.get());
        } else {
            System.out.println("no existe");
        }
        Optional<Vehiculo> vvehiculo2 = this.vehiculoService.readByPlaca("abc-124"); 
        if(vvehiculo2.isPresent()) {
            System.out.println("existe: " + vvehiculo2.get());
        } else {
            System.out.println("no existe");
        }
        List<Vehiculo> listaVehiculo = this.vehiculoService.readByFilters("chevrolet", null, null,null);
        listaVehiculo.forEach(System.out::print);
        List<Vehiculo> listaVehiculo2 = this.vehiculoService.readByFilters("chevrolet", null, null,1500.0);
        listaVehiculo2.forEach(System.out::print);
        List<Vehiculo> listaVehiculo3 = this.vehiculoService.readByFilters(null, null, null,null);
        listaVehiculo3.forEach(System.out::print);

        return 0;
    }

}
