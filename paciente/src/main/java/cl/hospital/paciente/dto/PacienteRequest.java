package cl.hospital.paciente.dto;

import java.time.LocalDate;


import cl.hospital.paciente.validation.ValidRun;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PacienteRequest {

    @NotBlank(message = "El RUN es obligatorio.")
    @Size(min = 8, max = 10, message = "El run debe tener entre 8 y 10 caracteres")
    @ValidRun(message = "El RUN debe ser valido y seguir el formato correcto")
    private String run;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min= 2,max = 100, message = "Los nombres deben tener entre 2 y 100 caracteres")
    private String nombres;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min= 2,max = 100, message = "Los apellidos deben tener entre 2 y 100 caracteres")
    private String apellidos;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @PastOrPresent(message = "La fecha de nacimiento no debe ser futura")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El correo es obligatorio.")
    @Email(message = "El correo debe ser valido.")
    @Size(max = 50, message = "El correo debe tener menos de 150 caracteres.")
    private String correo;

    @NotNull(message = "Debe especificar el ID del tipo de usuario")
    private Long idTipoUsuario;

    private String datoPersonal1;
    private String datoPersonal2;
    private String datoPersonal3;
    private String datoPersonal4;
    private String datoPersonal5;


}
