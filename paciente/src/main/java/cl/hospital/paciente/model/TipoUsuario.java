package cl.hospital.paciente.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "tipo_usuario")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TipoUsuario {

    @Id
    private Long id;

    private String nombre;

}
