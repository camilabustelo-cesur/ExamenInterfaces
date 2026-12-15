package cbustelo.huellas.exameninterfaces.data;

import cbustelo.huellas.exameninterfaces.models.Mascota;
import cbustelo.huellas.exameninterfaces.models.Visita;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VisitaDAO implements DAO<Visita> {

    private final MascotaDAO mascotaDAO;
    private Long siguienteId = 1L;

    public VisitaDAO(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    @Override
    public Optional<Visita> findById(Long id) {
        for (Visita visita : findAll()) {
            if (id != null && id.equals(visita.getId())) {
                return Optional.of(visita);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Visita> findAll() {
        List<Visita> visitas = new ArrayList<>();
        for (Mascota mascota : mascotaDAO.findAll()) {
            visitas.addAll(mascota.getVisitas());
        }
        return visitas;
    }

    @Override
    public Visita save(Visita visita) {
        Mascota mascota = buscarMascota(visita);
        visita.setId(siguienteId++);
        visita.setMascota(mascota);
        mascota.getVisitas().add(visita);
        return visita;
    }

    @Override
    public void update(Visita visita) {
        Mascota mascota = buscarMascota(visita);
        if (findById(visita.getId()).isEmpty()) {
            throw new IllegalArgumentException("No existe la visita con id " + visita.getId());
        }
        deleteById(visita.getId());
        visita.setMascota(mascota);
        mascota.getVisitas().add(visita);
    }

    @Override
    public void deleteById(Long id) {
        for (Mascota mascota : mascotaDAO.findAll()) {
            mascota.getVisitas().removeIf(visita -> id != null && id.equals(visita.getId()));
        }
    }

    private Mascota buscarMascota(Visita visita) {
        if (visita.getMascota() == null) {
            throw new IllegalArgumentException("La visita debe tener una mascota");
        }
        return mascotaDAO.findById(visita.getMascota().getId())
                .orElseThrow(() -> new IllegalArgumentException("La mascota de la visita no está guardada"));
    }
}
