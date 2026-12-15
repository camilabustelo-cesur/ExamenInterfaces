package cbustelo.huellas.exameninterfaces.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Visita {

    private Long id;
    private LocalDate fechaVisita;
    private String motivo;
    private BigDecimal importe;


    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Mascota mascota;
}
