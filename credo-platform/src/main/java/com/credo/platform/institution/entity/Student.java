package com.credo.platform.institution.entity;

import com.credo.platform.common.enums.UserStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;

    @Column(nullable = false, unique = true)
    private String rollNumber;

    @Column(nullable = false, unique = true)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "institution_id")
    private Institution institution;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    protected Student() {
    }

    public Student(
            String name,
            String rollNumber,
            String email,
            Institution institution
    ) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.email = email;
        this.institution = institution;
        this.status = UserStatus.ACTIVE;
    }

    public String getId() {
        return id;
    }

    public Institution getInstitution() {
        return institution;
    }
}
