package cl.hospital.paciente.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AtencionResponse {

    /* Esta mierda no se que chucha hace todavia */


    private Long id;
    private LocalDate fechaAtencion;
    private BigDecimal costo;
    private String comentario;
}
