package tn.esprit.autoloc.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Client;

public interface ClientRepository extends JpaRepository <Client,Long> {

    // ---------- Atelier JPQL ----------

    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r "
            + "GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}