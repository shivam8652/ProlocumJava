package in.prolocum.entity.lookup;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "degrees", schema = "masters")
public class Degree {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "degree_group_id", nullable = false)
    private DegreeGroup degreeGroup;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "code", nullable = false, length = 100)
    private String code;

    @Column(name = "requires_speciality", nullable = false)
    private Boolean requiresSpeciality;

    @Column(name = "is_active", nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Degree() {
    }

    public Long getId() {
        return id;
    }

    public DegreeGroup getDegreeGroup() {
        return degreeGroup;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Boolean getRequiresSpeciality() {
        return requiresSpeciality;
    }

    public Boolean getActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}