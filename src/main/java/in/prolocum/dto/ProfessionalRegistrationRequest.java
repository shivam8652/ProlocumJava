package in.prolocum.dto;

import jakarta.validation.constraints.*;

public record ProfessionalRegistrationRequest(

    @NotBlank
    @Pattern(regexp = "Dr\\.|Ms\\.|Mrs\\.|Mr\\.|M/S")
    String salutation,

    @NotBlank
    @Size(max = 100)
    String firstName,

    @NotBlank
    @Size(max = 100)
    String lastName,

    @NotNull
    @Min(18)
    @Max(80)
    Integer age,

    @NotBlank
    @Pattern(regexp = "Male|Female|Other")
    String sex,

    @NotNull
    @PositiveOrZero
    Integer experienceYears,

    @NotNull
    @Positive
    Long degreeId,

    @Positive
    Long specialityId,

    @NotBlank
    @Size(max = 100)
    String registrationNumber,

    @NotNull
    @Positive
    Long stateId,

    @NotBlank
    String address,

    @NotBlank
    @Size(max = 100)
    String city,

    @NotBlank
    @Pattern(regexp = "[0-9]{10}")
    String mobileNumber,

    @NotBlank
    @Email
    @Size(max = 255)
    String email,

    @NotBlank
    @Size(max = 100)
    String upiId,

    @NotBlank
    String registrationToken

) {}