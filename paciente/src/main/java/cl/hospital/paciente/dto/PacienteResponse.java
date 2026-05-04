package cl.hospital.paciente.dto;

import java.time.LocalDate;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacienteResponse {
    private Long id;
    private String run;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String correo;

    private Long idTipoUsuario;

    private String datoPersonal1;
    private String datoPersonal2;
    private String datoPersonal3;
    private String datoPersonal4;
    private String datoPersonal5;
}
