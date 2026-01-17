package com.credo.platform.institution.entity;

import com.credo.platform.common.enums.Role;
import com.credo.platform.common.enums.UserStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "institution_users")
public class InstitutionUser {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "institution_id")
    private Institution institution;

    protected InstitutionUser() {
    }

    public InstitutionUser(
            String name,
            String email,
            Role role,
            Institution institution
    ) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.institution = institution;
        this.status = UserStatus.ACTIVE;
    }

    public String getId() {
        return id;
    }

    public Role getRole() {
        return role;
    }

    public Institution getInstitution() {
        return institution;
    }

    public void deactivate() {
        this.status = UserStatus.INACTIVE;
    }
}
