package com.credo.platform.institution.service;

import com.credo.platform.common.exceptions.ResourceAlreadyExistsException;
import com.credo.platform.common.exceptions.ResourceNotFoundException;
import com.credo.platform.institution.entity.Institution;
import com.credo.platform.institution.repository.InstitutionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstitutionService {

    private final InstitutionRepository institutionRepository;

    public InstitutionService(InstitutionRepository institutionRepository) {
        this.institutionRepository = institutionRepository;
    }

    public Institution create(Institution institution) {
        if (institutionRepository.existsByCode(institution.getCode())) {
            throw new ResourceAlreadyExistsException("Institution already exists");
        }
        return institutionRepository.save(institution);
    }

    public Institution getById(String id) {
        return institutionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Institution not found"));
    }

    public List<Institution> getAll() {
        return institutionRepository.findAll();
    }

    public Institution disable(String id) {
        Institution institution = getById(id);
        institution.deactivate();
        return institutionRepository.save(institution);
    }
}
