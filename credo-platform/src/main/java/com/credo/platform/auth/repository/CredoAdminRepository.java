package com.credo.platform.auth.repository;

import com.credo.platform.auth.entity.CredoAdmin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CredoAdminRepository extends JpaRepository<CredoAdmin, Long> {

    Optional<CredoAdmin> findByEmail(String email);
}
