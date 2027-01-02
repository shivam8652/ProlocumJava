package in.prolocum.entity;

import java.time.LocalDateTime;

import in.prolocum.entity.lookup.Degree;
import in.prolocum.entity.lookup.Speciality;
import in.prolocum.entity.lookup.State;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "professional_profiles", schema = "masters")
public class ProfessionalProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 10)
    private String salutation;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false, length = 20)
    private String sex;

    @Column(name = "experience_years", nullable = false)
    private Integer experienceYears;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "degree_id", nullable = false)
    private Degree degree;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "speciality_id")
    private Speciality speciality;

    @Column(name = "registration_number",
            nullable = false, length = 100)
    private String registrationNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "state_id", nullable = false)
    private State state;

    @Column(nullable = false, columnDefinition = "text")
    private String address;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(name = "mobile_number",
            nullable = false, length = 20)
    private String mobileNumber;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(name = "upi_id", nullable = false, length = 100)
    private String upiId;

    @Column(name = "created_at",
            insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at",
            insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    // Default Constructor
    protected ProfessionalProfile() {
    }

    // Parameterized Constructor
    public ProfessionalProfile(
            User user,
            String salutation,
            String firstName,
            String lastName,
            Integer age,
            String sex,
            Integer experienceYears,
            Degree degree,
            Speciality speciality,
            String registrationNumber,
            State state,
            String address,
            String city,
            String mobileNumber,
            String email,
            String upiId) {

        this.user = user;
        this.salutation = salutation;
        this.firstName = firstName;
        this.lastName = lastName;

        this.name = salutation + " " + firstName + " " + lastName;

        this.age = age;
        this.sex = sex;
        this.experienceYears = experienceYears;
        this.degree = degree;
        this.speciality = speciality;
        this.registrationNumber = registrationNumber;
        this.state = state;
        this.address = address;
        this.city = city;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.upiId = upiId;
    }

    // Getter Methods

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getName() {
        return name;
    }

    public String getSalutation() {
        return salutation;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Integer getAge() {
        return age;
    }

    public String getSex() {
        return sex;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public Degree getDegree() {
        return degree;
    }

    public Speciality getSpeciality() {
        return speciality;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public State getState() {
        return state;
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getUpiId() {
        return upiId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}