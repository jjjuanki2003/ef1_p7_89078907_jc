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
@Table(name = "auditorias")
public class Auditoria {

    @Id
    @SequenceGenerator(name = "seq_audi", sequenceName= "seq_audi", allocationSize=1 )
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator = "seq_audi")
    @Column(name = "audi_id")
    private Integer id;
    @Column(name = "audi_nombre_metodo")
    private String nombreMetodo;
    @Column(name = "fecha_hora_ejecucion")
    private LocalDateTime fechaEjecucion;
    @Column(name = "tiempo_ejecucion")
    private long tiempoEjecucion;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombreMetodo() {
        return nombreMetodo;
    }
    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }
    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }
    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }
    public long getTiempoEjecucion() {
        return tiempoEjecucion;
    }
    public void setTiempoEjecucion(long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Auditoria{");
        sb.append("id=").append(id);
        sb.append(", nombreMetodo=").append(nombreMetodo);
        sb.append(", fechaEjecucion=").append(fechaEjecucion);
        sb.append(", tiempoEjecucion=").append(tiempoEjecucion);
        sb.append('}');
        return sb.toString();
    }

    

}
