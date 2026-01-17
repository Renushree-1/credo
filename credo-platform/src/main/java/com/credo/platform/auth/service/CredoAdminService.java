package com.credo.platform.auth.service;

import com.credo.platform.auth.entity.CredoAdmin;
import com.credo.platform.auth.repository.CredoAdminRepository;
import org.springframework.stereotype.Service;

@Service
public class CredoAdminService {

    private final CredoAdminRepository repository;

    public CredoAdminService(CredoAdminRepository repository) {
        this.repository = repository;
    }

    public CredoAdmin loadByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }
}
