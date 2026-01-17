package com.credo.platform.institution.repository;

import com.credo.platform.institution.entity.InstitutionUser;
import com.credo.platform.common.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InstitutionUserRepository
        extends JpaRepository<InstitutionUser, String> {

    List<InstitutionUser> findByInstitution_Id(String institutionId);

    List<InstitutionUser> findByRole(Role role);
}
