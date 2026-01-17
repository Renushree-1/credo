package com.credo.platform.institution.repository;

import com.credo.platform.institution.entity.Institution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InstitutionRepository
        extends JpaRepository<Institution, String> {

    Optional<Institution> findByCode(String code);

    boolean existsByCode(String code);
}
