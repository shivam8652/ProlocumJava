package in.prolocum.dto.lookup;

public record DegreeResponse(
        Long id,
        String name,
        String code,
        Boolean requiresSpeciality
) {
}