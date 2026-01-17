package com.credo.platform.institution.entity;

import com.credo.platform.common.enums.InstitutionStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "institutions")
public class Institution {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private String code;

    @Enumerated(EnumType.STRING)
    private InstitutionStatus status;

    private LocalDateTime createdAt;

    protected Institution() {
    }

    public Institution(String name, String code) {
        this.name = name;
        this.code = code;
        this.status = InstitutionStatus.PENDING_APPROVAL;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public InstitutionStatus getStatus() {
        return status;
    }

    public void activate() {
        this.status = InstitutionStatus.ACTIVE;
    }

    public void block() {
        this.status = InstitutionStatus.BLOCKED;
    }
}
