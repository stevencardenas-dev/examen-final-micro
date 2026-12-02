package co.edu.ufps.medicos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Medico{


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;

    @NotBlank
    private String especialidad;

    @NotNull
    @Min(0)
    private Integer cuposDisponibles;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getnombre() { return nombre; }
    public void setnombre(String nombre) { this.nombre = nombre; }

    public String getespecialidad() { return especialidad; }
    public void setespecialidad(String especialidad) { this.especialidad = especialidad; }

    public Integer getcuposDisponibles() { return cuposDisponibles; }
    public void setcuposDisponibles(Integer cuposDisponibles) { this.cuposDisponibles = cuposDisponibles; }

}