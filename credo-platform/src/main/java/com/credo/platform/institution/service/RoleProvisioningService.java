package com.credo.platform.institution.service;

import com.credo.platform.common.enums.Role;
import com.credo.platform.institution.entity.InstitutionUser;
import com.credo.platform.institution.repository.InstitutionUserRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleProvisioningService {

    private final InstitutionUserRepository userRepository;

    public RoleProvisioningService(InstitutionUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public InstitutionUser assignRole(InstitutionUser user, Role role) {
        user.assignRole(role);
        return userRepository.save(user);
    }
}
