package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.repository.MaintenanceRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceService implements ICrudService<Maintenance, Long> {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    public List<Maintenance> retrieveAll() {
        return maintenanceRepository.findAll();
    }

    @Override
    public Maintenance retrieve(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance introuvable : " + id));
    }

    @Override
    public Maintenance add(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public Maintenance modify(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public void remove(Long id) {
        maintenanceRepository.deleteById(id);
    }

    // ---------- Atelier Keywords ----------

    public List<Maintenance> rechercherFinEntre(LocalDate debut, LocalDate fin) {
        return maintenanceRepository.findByDateFinBetween(debut, fin);
    }
}