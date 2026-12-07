package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService implements ICrudService<Reservation, Long> {

    private final ReservationRepository reservationRepository;

    @Override
    public List<Reservation> retrieveAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieve(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable : " + id));
    }

    @Override
    public Reservation add(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public Reservation modify(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void remove(Long id) {
        reservationRepository.deleteById(id);
    }

    // ---------- Atelier Keywords ----------

    public List<Reservation> rechercherDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    public List<Reservation> rechercherFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }
}