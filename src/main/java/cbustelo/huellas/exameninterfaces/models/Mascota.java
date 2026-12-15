package cbustelo.huellas.exameninterfaces.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mascota {

    private Long id;
    private String nombre;
    private Especie especie;
    private LocalDate fechaNacimiento;
    private String nombreDueno;
    private String telefonoDueno;

    private final List<Visita> visitas = new ArrayList<>();

    public LocalDate getUltimaVisita() {
        LocalDate ultima = null;
        for (Visita visita : visitas) {
            LocalDate fecha = visita.getFechaVisita();
            if (fecha != null && (ultima == null || fecha.isAfter(ultima))) {
                ultima = fecha;
            }
        }
        return ultima;
    }
}
