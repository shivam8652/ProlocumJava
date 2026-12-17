package in.prolocum.dto;

public record UserDto(Integer userId,String name,String email,String password,
                      String phone,String gender,String status,String role) {
}
