package cl.hospital.paciente.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PacienteUpdateRequest {

    /*
    esta clase solo debe ser usada para el metodo put o patch 
    */

    @Size(min = 2, max = 100, message = "Los nombres deben tener minimo 2 y un maximo de 100 caracteres.")
    private String nombres;


    @Size(min = 2, max = 100, message = "Los apellidos deben tener minimo 2 y un maximo de 100 caracteres.")
    private String apellidos;


    @PastOrPresent(message = "La fecha no debe ser futura")
    private LocalDate fechaNacimiento;

    @Email(message = "El correo debe ser valido")
    @Size(max = 50, message = "Debe tener un maximo de 50 caracteres")
    private String correo;

}
