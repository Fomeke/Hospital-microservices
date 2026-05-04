package cl.hospital.paciente.model;

import java.time.LocalDate;



import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "paciente")
@Builder
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_paciente")
    private Long id;

    @Column(unique = true,name = "run",nullable = false)
    private String run;

    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String correo;
    
    /*el fetch mejora el rendimiento, carga los datos del tipo de usuario solo carga si se pide. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo") /* se conecta a la tabla */
    private TipoUsuario tipo;

    /* aca se le indica que comparten id, y el cascade que cualquier
    operacion crud que se realize en esta tabla se haga en ficha*/
    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL)
    private FichaPaciente ficha;

}
