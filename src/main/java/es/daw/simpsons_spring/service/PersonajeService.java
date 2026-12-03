<<<<<<< HEAD

=======
>>>>>>> 21eaaaa0903ffad8b2bc0dbbe803a00fe1f9c575
package es.daw.simpsons_spring.service;

import es.daw.simpsons_spring.model.Personaje;
import es.daw.simpsons_spring.repository.PersonajeRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

/**
<<<<<<< HEAD
 * Aquí vive TODA la lógica de los streams.
 * El controlador no filtra ni ordena.
=======
 * Lógica de negocio
>>>>>>> 21eaaaa0903ffad8b2bc0dbbe803a00fe1f9c575
 */
@Service
public class PersonajeService {

<<<<<<< HEAD
    // Inyección de dependencias por constructor
    private final PersonajeRepository repositorio;
=======

    // En Spring no usamos new, 2 pasos:
    private final PersonajeRepository repositorio ;
>>>>>>> 21eaaaa0903ffad8b2bc0dbbe803a00fe1f9c575

    public PersonajeService(PersonajeRepository repositorio) {
        this.repositorio = repositorio;
    }

<<<<<<< HEAD
    /**
     * Busca personajes aplicando los filtros seleccionados.
     *
     * @param lugar lugar donde se encuentra el personaje
     * @param edadMax edad máxima
     * @param ocupacion ocupación del personaje
     * @param ordenarPor criterio de ordenación
     * @param descendente indica si el orden es descendente
     * @param limite número máximo de resultados
     * @param soloFamilia muestra solamente la familia Simpson
     * @return lista de personajes filtrados y ordenados
     */
    public List<Personaje> buscar(
            String lugar,
            Integer edadMax,
            String ocupacion,
            String ordenarPor,
            boolean descendente,
            Integer limite,
            boolean soloFamilia
    ) {

        return repositorio.findAll().stream()

                // Filtrar por lugar
                .filter(p -> lugar == null || lugar.isBlank()
                        || p.lugar().equalsIgnoreCase(lugar))

                // Filtrar por edad máxima
                .filter(p -> edadMax == null || p.edad() <= edadMax)

                // Filtrar por ocupación
                .filter(p -> ocupacion == null || ocupacion.isBlank()
                        || p.ocupacion().equalsIgnoreCase(ocupacion))

                // Mostrar solamente la familia Simpson
                .filter(p -> !soloFamilia || p.principal())

                // Ordenar según el criterio seleccionado
                .sorted(crearComparador(ordenarPor, descendente))

                // Limitar el número de resultados
                .limit(limite == null ? Integer.MAX_VALUE : limite)

                // Convertir el Stream en una lista
                .toList();
    }

    /**
     * Obtiene todos los lugares disponibles,
     * sin repetidos y ordenados alfabéticamente.
     *
     * @return lista de lugares
     */
    public List<String> lugaresDisponibles() {

        return repositorio.findAll().stream()
                .map(Personaje::lugar)
                .distinct()
                .sorted()
                .toList();
    }

    /**
     * Obtiene todas las ocupaciones disponibles,
     * sin repetidos y ordenadas alfabéticamente.
     *
     * @return lista de ocupaciones
     */
    public List<String> ocupacionesDisponibles() {

        return repositorio.findAll().stream()
                .map(Personaje::ocupacion)
                .distinct()
                .sorted()
                .toList();
    }

    /**
     * Crea el comparador según el criterio elegido.
     *
     * @param ordenarPor criterio de ordenación
     * @param descendente indica si el orden es descendente
     * @return comparador de personajes
     */
    private Comparator<Personaje> crearComparador(
            String ordenarPor,
            boolean descendente
    ) {

        Comparator<Personaje> comparator = switch (
                ordenarPor == null ? "" : ordenarPor
                ) {

            case "edad" ->
                    Comparator.comparingInt(Personaje::edad);

            case "apellido" ->
                    Comparator.comparing(Personaje::apellido);

            case "lugar" ->
                    Comparator.comparing(Personaje::lugar);

            default ->
                    Comparator.comparing(Personaje::nombre);
        };

        // Invertir el criterio principal si es descendente
        if (descendente) {
            comparator = comparator.reversed();
        }

        // Si hay empate, ordenar por nombre
        return comparator.thenComparing(Personaje::nombre);
    }
=======

        public List<Personaje> buscar(String lugar,
                                      Integer edadMax,
                                      String ocupacion, //NUEVO
                                      String ordenarPor, // pendiente
                                      boolean descendente, // pendiente
                                      Integer limite,
                                      boolean soloFamilia
        ) {


            return repositorio.findAll().stream()
                    //filter deja pasar solo los que cumplen la condición
                    .filter( p -> lugar == null || lugar.isBlank() || p.lugar().equalsIgnoreCase(lugar))
                    .filter(p -> edadMax == null || p.edad() <= edadMax)
                    //MEJORA 1
                    .filter(p -> ocupacion == null || ocupacion.isBlank() || p.ocupacion().equalsIgnoreCase(ocupacion))
                    //MEJORA 3
                    .filter(p-> !soloFamilia || p.principal())
                    //.sorted( (p1, p2) -> p1.nombre().compareTo(p2.nombre()))
                    .sorted(crearComparador(ordenarPor, descendente))
                    //.sorted(Comparator.comparing(Personaje::nombre))
                    .limit(limite == null? Integer.MAX_VALUE : limite)
                    .toList();
        }

        /**
         *
         * @return
         */
        public List<String> lugaresDisponibles(){
            // FORMA 1: funcional
            return repositorio.findAll().stream()
                    //.map(p -> p.lugar())
                    .map(Personaje::lugar)
                    .distinct()
                    .sorted()
                    .toList();
            //.collect(Collectors.toList());
            // FORMA 2: IMPERATIVO

            // FORMA 3: convierto a Set (conjunto no repetido..)

        }

        /**
         *
         * @return
         */
        public List<String> ocupacionesDisponibles(){
            return repositorio.findAll().stream()
                    .map(Personaje::ocupacion)
                    .distinct()
                    .sorted()
                    .toList();
        }

        /**
         *
         * @param ordenarPor
         * @param descendente
         * @return
         */
        private Comparator<Personaje> crearComparador(String ordenarPor, boolean descendente) {
            Comparator<Personaje> comparator = switch(ordenarPor == null ? "" : ordenarPor){

                //case "edad" -> Comparator.comparingInt(p -> p.edad()); lambda
                case "edad" -> Comparator.comparingInt(Personaje::edad).thenComparing(Personaje::nombre);
                case "apellido" -> Comparator.comparing(Personaje::apellido).thenComparing(Personaje::nombre);

                //MEJORA 2 Añadir "Ordenar por lugar" (y, si empatan, por nombre).
                case "lugar" -> Comparator.comparing(Personaje::lugar).thenComparing(Personaje::nombre);
                default -> Comparator.comparing(Personaje::nombre);

            };
            return descendente ? comparator.reversed() : comparator;
        }

>>>>>>> 21eaaaa0903ffad8b2bc0dbbe803a00fe1f9c575

}
