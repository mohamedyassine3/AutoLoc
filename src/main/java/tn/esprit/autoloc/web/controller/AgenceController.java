package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.AgenceService;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences")
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final AgenceService agenceService;

    @Operation(summary = "Lister les agences", description = "Retourne toutes les agences")
    @GetMapping
    public List<Agence> getAll() {
        return agenceService.retrieveAll();
    }

    @Operation(summary = "Retourner une agence", description = "Retourne une agence par id")
    @GetMapping("/{id}")
    public Agence getOne(@PathVariable Long id) {
        return agenceService.retrieve(id);
    }

    @Operation(summary = "Ajouter une agence")
    @PostMapping
    public Agence create(@RequestBody Agence a) {
        return agenceService.add(a);
    }

    @Operation(summary = "Modifier une agence")
    @PutMapping
    public Agence update(@RequestBody Agence a) {
        return agenceService.modify(a);
    }

    @Operation(summary = "Supprimer une agence")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        agenceService.remove(id);
    }

    // ---------- Atelier Keywords ----------

    @Operation(summary = "Agences d'une ville")
    @GetMapping("/recherche/ville")
    public List<Agence> parVille(@RequestParam String ville) {
        return agenceService.rechercherParVille(ville);
    }

    @Operation(summary = "Agences dont le nom se termine par un texte")
    @GetMapping("/recherche/nom-se-termine")
    public List<Agence> nomSeTermine(@RequestParam String texte) {
        return agenceService.rechercherNomSeTerminePar(texte);
    }
}