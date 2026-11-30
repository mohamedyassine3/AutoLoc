package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;
import tn.esprit.autoloc.web.dto.EmployeRequestDTO;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeService implements ICrudService<Employe, Long> {

    private static final String EMPLOYE = "Employé";
    private static final String AGENCE = "Agence";

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    public List<Employe> retrieveAll() {
        return employeRepository.findAll();
    }

    @Override
    public Employe retrieve(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(EMPLOYE, id));
    }

    @Override
    public Employe add(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public Employe modify(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        employeRepository.deleteById(id);
    }

    @Transactional
    public Employe creer(EmployeRequestDTO dto) {
        Agence agence = chargerAgence(dto.agenceId());
        return employeRepository.save(employeMapper.toEntity(dto, agence));
    }

    @Transactional
    public Employe mettreAJour(Long id, EmployeRequestDTO dto) {
        Employe employe = retrieve(id);
        employeMapper.updateEntity(employe, dto, chargerAgence(dto.agenceId()));
        return employeRepository.save(employe);
    }

    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = retrieve(idEmploye);
        if (employe.getAgence() == null) {
            throw new IllegalStateException("L'employé " + idEmploye + " n'est affecté à aucune agence");
        }
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = retrieve(idEmploye);
        Agence agence = chargerAgence(idAgence);
        if (employe.getAgence() != null) {
            throw new IllegalStateException("L'employé " + idEmploye
                    + " appartient déjà à une agence : désaffectez-le d'abord");
        }
        employe.setAgence(agence);
        return employeRepository.save(employe);
    }

    private Agence chargerAgence(Long idAgence) {
        if (idAgence == null) {
            return null;
        }
        return agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException(AGENCE, idAgence));
    }
}