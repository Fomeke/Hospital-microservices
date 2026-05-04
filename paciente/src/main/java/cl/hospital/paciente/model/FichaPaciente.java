package cl.hospital.paciente.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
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
@Table(name = "ficha_paciente")
@Builder
public class FichaPaciente {

    @Id
    private Long idPaciente;

    @Column(name = "datos_personales")
    private String datoPersonal;

    @Column(name = "datos_personales_2")
    private String datoPersonal2;
    
    @Column(name = "datos_personales_3")
    private String datoPersonal3;
    
    @Column(name = "datos_personales_4")
    private String datoPersonal4;
    
    @Column(name = "datos_personales_5")
    private String datoPersonal5;


    @OneToOne
    @MapsId
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;
}
