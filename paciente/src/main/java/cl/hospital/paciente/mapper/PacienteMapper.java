package cl.hospital.paciente.mapper;

import org.springframework.stereotype.Component;

import cl.hospital.paciente.dto.PacienteRequest;
import cl.hospital.paciente.dto.PacienteResponse;
import cl.hospital.paciente.model.FichaPaciente;
import cl.hospital.paciente.model.Paciente;
import cl.hospital.paciente.model.TipoUsuario;

@Component
public class PacienteMapper {

    public Paciente fromRequest(PacienteRequest request, TipoUsuario tipoExistente){
        Paciente paciente = Paciente.builder()
                .run(request.getRun())
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .fechaNacimiento(request.getFechaNacimiento())
                .correo(request.getCorreo())
                .tipo(tipoExistente)
                .build();


        FichaPaciente ficha = FichaPaciente.builder()
                        .datoPersonal(request.getDatoPersonal1())
                        .datoPersonal2(request.getDatoPersonal2())
                        .datoPersonal3(request.getDatoPersonal3())
                        .datoPersonal4(request.getDatoPersonal4())
                        .datoPersonal5(request.getDatoPersonal5())
                        .build();

        ficha.setPaciente(paciente);
        paciente.setFicha(ficha);

        return paciente;
    }

    public PacienteResponse toResponse(Paciente paciente){
        return PacienteResponse.builder()
                    .id(paciente.getId())
                    .run(paciente.getRun())
                    .nombres(paciente.getNombres())
                    .apellidos(paciente.getApellidos())
                    .fechaNacimiento(paciente.getFechaNacimiento())
                    .correo(paciente.getCorreo())
                    .build();
    }
}
