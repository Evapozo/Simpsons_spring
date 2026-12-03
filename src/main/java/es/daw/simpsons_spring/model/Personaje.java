package es.daw.simpsons_spring.model;

/**
 * getters, setteres, equals, hasCode, toString...
 * @param nombre
 * @param apellido
 * @param edad
 * @param ocupacion
 * @param lugar
 * @param principal
<<<<<<< HEAD
 * se accede a los atributos sin getters ni setters; homer.nombre()
=======
>>>>>>> 21eaaaa0903ffad8b2bc0dbbe803a00fe1f9c575
 */
public record Personaje(
        String nombre,
        String apellido,
        int edad,
        String ocupacion,
        String lugar, // sitio donde se suel ver al personaje... casa, escuela
        boolean principal // ¿es de la familia protagista
) {

    // Opcional, puedo tener método propios

    public String nombreCompleto() {
<<<<<<< HEAD

        return apellido.isBlank()
                ? nombre : nombre + " " + apellido;
    }

    public boolean esMenor(){

=======
        return apellido.isBlank() ? nombre : nombre +" "+apellido;
    }

    public boolean esMenor(){
>>>>>>> 21eaaaa0903ffad8b2bc0dbbe803a00fe1f9c575
        return edad < 18;
    }

}