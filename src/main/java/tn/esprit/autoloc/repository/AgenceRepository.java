package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByVille(String ville);                      // scénario 4
    List<Agence> findByNomEndingWithIgnoreCase(String suffixe);  // scénario 7

    // ---------- Atelier JPQL ----------

    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v "
            + "GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}