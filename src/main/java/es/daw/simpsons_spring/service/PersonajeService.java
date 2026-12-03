
package es.daw.simpsons_spring.service;

import es.daw.simpsons_spring.model.Personaje;
import es.daw.simpsons_spring.repository.PersonajeRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

/**
 * Aquí vive TODA la lógica de los streams.
 * El controlador no filtra ni ordena.
 */
@Service
public class PersonajeService {

    // Inyección de dependencias por constructor
    private final PersonajeRepository repositorio;

    public PersonajeService(PersonajeRepository repositorio) {
        this.repositorio = repositorio;
    }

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

}
