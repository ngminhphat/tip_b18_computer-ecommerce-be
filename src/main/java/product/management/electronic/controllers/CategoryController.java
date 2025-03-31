package product.management.electronic.controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.CategoryDto;
import product.management.electronic.response.ApiResponse;
import product.management.electronic.services.CategoryService;
import java.util.List;


@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @Operation(summary = "Get all category")
    @GetMapping("/getAllCatagories")
    public ResponseEntity<ApiResponse> getAllCategories() {
        List<CategoryDto> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), categories));
    }

    @Operation(summary = "Get list category by type")
    @GetMapping("/getCategoriesByType/{type}")
    public ResponseEntity<ApiResponse> getCategoriesByType(@PathVariable String type) {
        List<CategoryDto> categories = categoryService.findByType(type);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(),categories));
    }
}
