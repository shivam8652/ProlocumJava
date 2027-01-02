package in.prolocum.dto;

public record ProfessionalProfileResponse(

        Long userId,
        Long profileId,

        String roleCode,
        String salutation,
        String firstName,
        String lastName,
        String name,

        Integer age,
        String sex,
        Integer experienceYears,

        LookupName degreeGroup,
        DegreeInfo degree,
        LookupName speciality,

        String registrationNumber,

        LookupCode state,

        String address,
        String city,
        String mobileNumber,
        String email,
        String upiId

) {

    public record LookupName(
            Long id,
            String name
    ) {}

    public record LookupCode(
            Long id,
            String name,
            String code
    ) {}

    public record DegreeInfo(
            Long id,
            String name,
            String code,
            Boolean requiresSpeciality
    ) {}
}