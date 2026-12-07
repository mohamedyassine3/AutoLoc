package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.MaintenanceService;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Maintenances", description = "Gestion des maintenances")
@RestController
@RequestMapping("/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    @Operation(summary = "Lister les maintenances", description = "Retourne toutes les maintenances")
    @GetMapping
    public List<Maintenance> getAll() {
        return maintenanceService.retrieveAll();
    }

    @Operation(summary = "Retourner une maintenance", description = "Retourne une maintenance par id")
    @GetMapping("/{id}")
    public Maintenance getOne(@PathVariable Long id) {
        return maintenanceService.retrieve(id);
    }

    @Operation(summary = "Ajouter une maintenance")
    @PostMapping
    public Maintenance create(@RequestBody Maintenance m) {
        return maintenanceService.add(m);
    }

    @Operation(summary = "Modifier une maintenance")
    @PutMapping
    public Maintenance update(@RequestBody Maintenance m) {
        return maintenanceService.modify(m);
    }

    @Operation(summary = "Supprimer une maintenance", description = "Supprime une maintenance par id")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        maintenanceService.remove(id);
    }

    // ---------- Atelier Keywords ----------

    @Operation(summary = "Maintenances dont la fin est entre deux dates")
    @GetMapping("/recherche/fin-entre")
    public List<Maintenance> finEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return maintenanceService.rechercherFinEntre(debut, fin);
    }
}