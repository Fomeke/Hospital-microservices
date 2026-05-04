package cl.hospital.paciente.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiErrorResponse { /* POJO plain old java object */

    private LocalDateTime timestamp; /*indica fecha y hora del error, vital para soporte y rastreo de logs */
    private Integer status; /* tira el codigo numerico HTTP */
    private String error;/*nombre del error */
    private String path; /* la url que el usuario intento usar cuando fallo */
    private List<String> errors; /* una lista de los errores */
}
