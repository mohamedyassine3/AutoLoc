package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.EmployeService;
import tn.esprit.autoloc.web.dto.EmployeRequestDTO;
import tn.esprit.autoloc.web.dto.EmployeResponseDTO;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@Tag(name = "Employes", description = "Gestion des employés")
@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final EmployeService employeService;
    private final EmployeMapper employeMapper;

    @Operation(summary = "Lister les employés", description = "Retourne tous les employés")
    @GetMapping
    public List<EmployeResponseDTO> getAll() {
        return employeService.retrieveAll().stream().map(employeMapper::toResponse).toList();
    }

    @Operation(summary = "Retourner un employé", description = "Retourne un employé par id")
    @GetMapping("/{id}")
    public EmployeResponseDTO getOne(@PathVariable Long id) {
        return employeMapper.toResponse(employeService.retrieve(id));
    }

    @Operation(summary = "Ajouter un employé")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeResponseDTO create(@Valid @RequestBody EmployeRequestDTO dto) {
        return employeMapper.toResponse(employeService.creer(dto));
    }

    @Operation(summary = "Modifier un employé")
    @PutMapping("/{id}")
    public EmployeResponseDTO update(@PathVariable Long id, @Valid @RequestBody EmployeRequestDTO dto) {
        return employeMapper.toResponse(employeService.mettreAJour(id, dto));
    }

    @Operation(summary = "Supprimer un employé")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        employeService.remove(id);
    }

    @Operation(summary = "Désaffecter un employé", description = "Retire l'employé de son agence actuelle")
    @PutMapping("/{idEmploye}/desaffecter")
    public EmployeResponseDTO desaffecter(@PathVariable Long idEmploye) {
        return employeMapper.toResponse(employeService.desaffecterEmploye(idEmploye));
    }

    @Operation(summary = "Affecter un employé à une agence",
            description = "L'employé ne doit appartenir à aucune agence (désaffecter d'abord)")
    @PutMapping("/{idEmploye}/affecter/{idAgence}")
    public EmployeResponseDTO affecter(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return employeMapper.toResponse(employeService.affecterEmploye(idEmploye, idAgence));
    }
}