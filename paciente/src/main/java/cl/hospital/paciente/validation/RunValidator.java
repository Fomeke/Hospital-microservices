package cl.hospital.paciente.validation;



import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RunValidator implements ConstraintValidator<ValidRun,String>{
    private static final String RUN_PATTERN = "^\\d{6,8}-[\\dKk]$";

    private String calcularDv(int numero){

        int suma = 0;
        int multi = 2;

        while(numero != 0){
            suma += (numero % 10) * multi; /* Que parta de derecha a izquierda */
            numero /= 10; /* hace avanzar el proceso */
            multi = multi == 7 ? 2 :multi +1; /* si llega a 7 se reinicia a 2 */
        }

        int resto = 11 - (suma % 11);/* retorna el residuo de la division de la suma y esa la resta en 11 */


        return switch (resto){
            case 11 -> "0";
            case 10 -> "K";
            default -> String.valueOf(resto);
        };
    }

    private boolean validarRut(String rut){
        if(rut == null || rut.isBlank()){
            return false;
        }
        if(!rut.matches(RUN_PATTERN))
            return false;

        String[] partes = rut.split("-"); /* corta el rut donde esta el guion */
        int numero = Integer.parseInt((partes[0]));/*numero se queda con el cuerpo */
        String dvIngresado = partes[1].toUpperCase();/*se queda con el dv */
        String dvCalculado = calcularDv(numero);
        
        return dvIngresado.equals(dvCalculado);/* verifica si el dv es correcto al cuerpo del rut */
    }

    public boolean isValid(String run, ConstraintValidatorContext a){
        return validarRut(run);
    }

}
