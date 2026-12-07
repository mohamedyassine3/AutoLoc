package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeService;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Vehicules", description = "Gestion des véhicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final VehiculeService vehiculeService;

    public record VehiculeRequestDTO(
            @NotBlank(message = "L'immatriculation est obligatoire") String immatriculation,
            @NotBlank(message = "La marque est obligatoire") String marque,
            @NotBlank(message = "Le modèle est obligatoire") String modele,
            @NotNull(message = "La catégorie est obligatoire") CategorieVehicule categorie,
            @NotNull(message = "Le tarif journalier est obligatoire") BigDecimal tarifJournalier,
            @NotNull(message = "Le statut est obligatoire") StatutVehicule statut,
            Long agenceId) {
    }

    @Operation(summary = "Lister les véhicules", description = "Retourne tous les véhicules")
    @GetMapping
    public List<Vehicule> getAll() {
        return vehiculeService.retrieveAll();
    }

    @Operation(summary = "Retourner un véhicule", description = "Retourne un véhicule par id")
    @GetMapping("/{id}")
    public Vehicule getOne(@PathVariable Long id) {
        return vehiculeService.retrieve(id);
    }

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    public Vehicule create(@Valid @RequestBody VehiculeRequestDTO dto) {
        Vehicule v = vehiculeService.add(appliquer(new Vehicule(), dto));
        if (dto.agenceId() != null) {
            return vehiculeService.affecterVehicule(v.getIdVehicule(), dto.agenceId());
        }
        return v;
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @Valid @RequestBody VehiculeRequestDTO dto) {
        Vehicule v = vehiculeService.modify(appliquer(vehiculeService.retrieve(id), dto));
        if (dto.agenceId() != null) {
            return vehiculeService.affecterVehicule(id, dto.agenceId());
        }
        return v;
    }

    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeService.remove(id);
    }

    // ---------- Affectations ----------

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/{idVehicule}/affecter/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @Operation(summary = "Installer un équipement sur un véhicule")
    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ---------- Atelier Keywords ----------

    @Operation(summary = "Véhicules d'une marque")
    @GetMapping("/recherche/marque")
    public List<Vehicule> parMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @Operation(summary = "Véhicules d'une catégorie")
    @GetMapping("/recherche/categorie")
    public List<Vehicule> parCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @Operation(summary = "Véhicules disponibles")
    @GetMapping("/recherche/disponibles")
    public List<Vehicule> disponibles() {
        return vehiculeService.rechercherDisponibles();
    }

    @Operation(summary = "Véhicules dont la marque contient un texte")
    @GetMapping("/recherche/marque-contient")
    public List<Vehicule> marqueContient(@RequestParam String texte) {
        return vehiculeService.rechercherMarqueContient(texte);
    }

    @Operation(summary = "Véhicules dont le modèle commence par un préfixe")
    @GetMapping("/recherche/modele-commence-par")
    public List<Vehicule> modeleCommencePar(@RequestParam String prefixe) {
        return vehiculeService.rechercherModeleCommencePar(prefixe);
    }

    @Operation(summary = "Véhicules dont le tarif journalier est supérieur à une valeur")
    @GetMapping("/recherche/tarif-superieur")
    public List<Vehicule> tarifSuperieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieur(tarif);
    }

    @Operation(summary = "Véhicules dont le tarif journalier est inférieur à une valeur")
    @GetMapping("/recherche/tarif-inferieur")
    public List<Vehicule> tarifInferieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifInferieur(tarif);
    }

    @Operation(summary = "Véhicules dont le tarif journalier est supérieur ou égal à une valeur")
    @GetMapping("/recherche/tarif-superieur-egal")
    public List<Vehicule> tarifSuperieurOuEgal(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieurOuEgal(tarif);
    }

    @Operation(summary = "Véhicules disponibles d'une marque")
    @GetMapping("/recherche/marque-disponibles")
    public List<Vehicule> marqueEtDisponibles(@RequestParam String marque) {
        return vehiculeService.rechercherMarqueEtDisponibles(marque);
    }

    @Operation(summary = "Véhicules appartenant à l'une des deux catégories")
    @GetMapping("/recherche/deux-categories")
    public List<Vehicule> deuxCategories(@RequestParam CategorieVehicule categorie1,
                                         @RequestParam CategorieVehicule categorie2) {
        return vehiculeService.rechercherDeuxCategories(categorie1, categorie2);
    }

    @Operation(summary = "Véhicules d'une marque dont le tarif est inférieur à une valeur")
    @GetMapping("/recherche/marque-tarif-inferieur")
    public List<Vehicule> marqueTarifInferieur(@RequestParam String marque, @RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherMarqueTarifInferieur(marque, tarif);
    }

    @Operation(summary = "Véhicules disponibles triés par tarif croissant")
    @GetMapping("/recherche/disponibles-tarif-croissant")
    public List<Vehicule> disponiblesTriesParTarifCroissant() {
        return vehiculeService.disponiblesTriesParTarifCroissant();
    }

    @Operation(summary = "Tous les véhicules triés par tarif décroissant")
    @GetMapping("/recherche/tarif-decroissant")
    public List<Vehicule> tousTriesParTarifDecroissant() {
        return vehiculeService.tousTriesParTarifDecroissant();
    }

    private Vehicule appliquer(Vehicule v, VehiculeRequestDTO dto) {
        v.setImmatriculation(dto.immatriculation());
        v.setMarque(dto.marque());
        v.setModele(dto.modele());
        v.setCategorie(dto.categorie());
        v.setTarifJournalier(dto.tarifJournalier());
        v.setStatut(dto.statut());
        return v;
    }
}