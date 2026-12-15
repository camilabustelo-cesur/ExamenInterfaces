package cbustelo.huellas.exameninterfaces.data;

import cbustelo.huellas.exameninterfaces.models.Mascota;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MascotaDAO implements DAO<Mascota> {

    private final List<Mascota> mascotas = new ArrayList<>();
    private Long siguienteId = 1L;

    @Override
    public Optional<Mascota> findById(Long id) {
        for (Mascota mascota : mascotas) {
            if (mascota.getId().equals(id)) {
                return Optional.of(mascota);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Mascota> findAll() {
        return new ArrayList<>(mascotas);
    }

    @Override
    public Mascota save(Mascota mascota) {
        mascota.setId(siguienteId++);
        mascotas.add(mascota);
        return mascota;
    }

    @Override
    public void update(Mascota mascota) {
        Mascota guardada = findById(mascota.getId())
                .orElseThrow(() -> new IllegalArgumentException("No existe la mascota con id " + mascota.getId()));

        guardada.setNombre(mascota.getNombre());
        guardada.setEspecie(mascota.getEspecie());
        guardada.setFechaNacimiento(mascota.getFechaNacimiento());
        guardada.setNombreDueno(mascota.getNombreDueno());
        guardada.setTelefonoDueno(mascota.getTelefonoDueno());
    }

    @Override
    public void deleteById(Long id) {
        mascotas.removeIf(mascota -> mascota.getId().equals(id));
    }
}
