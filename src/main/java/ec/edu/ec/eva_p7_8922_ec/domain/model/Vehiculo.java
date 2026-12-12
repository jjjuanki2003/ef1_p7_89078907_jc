package ec.edu.ec.eva_p7_8922_ec.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {

    @Id
    @SequenceGenerator(name = "seq_vehiculo", sequenceName = "seq_vehiculo", allocationSize= 1)
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator = "seq_vehiculo")
    @Column(name = "vehiculo_id")
    private Integer id;
    @Column(name = "vehiculo_placa")
    private String placa;
    @Column(name = "vehiculo_marca")
    private String marca;
    @Column(name = "vehiculo_precio")
    private Double precio;
    @Column(name = "vehiculo_anio_fabricacion")
    private Long anioFabricacion;
    @Column(name = "vehiculo_fecha_registro")
    private LocalDateTime fechaRegistro;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public Double getPrecio() {
        return precio;
    }
    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    public Long getAnioFabricacion() {
        return anioFabricacion;
    }
    public void setAnioFabricacion(Long anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vehiculo{");
        sb.append("id=").append(id);
        sb.append(", placa=").append(placa);
        sb.append(", marca=").append(marca);
        sb.append(", precio=").append(precio);
        sb.append(", anioFabricacion=").append(anioFabricacion);
        sb.append(", fechaRegistro=").append(fechaRegistro);
        sb.append('}');
        return sb.toString();
    }

}
