package product.management.electronic.Dto.User;

public record AddUserDto(
        String username,
        String password,
        String email,
        String phone,
        String address
) {
}
