package product.management.electronic.dto;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddCategoryDto {
    private String name;
    private String type;
}
