package tn.esprit.autoloc.web.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeRequestDTO;
import tn.esprit.autoloc.web.dto.EmployeResponseDTO;

@Component
public class EmployeMapper {

    public Employe toEntity(EmployeRequestDTO dto, Agence agence) {
        Employe employe = new Employe();
        updateEntity(employe, dto, agence);
        return employe;
    }

    public void updateEntity(Employe employe, EmployeRequestDTO dto, Agence agence) {
        employe.setNom(dto.nom());
        employe.setPrenom(dto.prenom());
        employe.setRole(dto.role());
        employe.setAgence(agence);
    }

    public EmployeResponseDTO toResponse(Employe employe) {
        Long agenceId = employe.getAgence() == null ? null : employe.getAgence().getIdAgence();
        return new EmployeResponseDTO(employe.getIdEmploye(), employe.getNom(),
                employe.getPrenom(), employe.getRole(), agenceId);
    }
}