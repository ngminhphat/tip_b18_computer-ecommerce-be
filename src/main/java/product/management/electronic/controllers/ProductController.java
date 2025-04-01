package product.management.electronic.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.ProductDto;
import product.management.electronic.entities.Product;
import product.management.electronic.services.ProductService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    @GetMapping("/getAllProducts")
    public ResponseEntity<List<ProductDto>> getAllProducts(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "false") boolean sort,
            @RequestParam(defaultValue = "name") String sortBy
    ) {
        int pageIndex = Math.max(0, page - 1);
        if(name != null) {
            List<ProductDto> products = productService.getByName(name, pageIndex, size, sort, sortBy);
            return ResponseEntity.ok(products);
        }
        else{
            List<ProductDto> products = productService.getProducts(pageIndex, size, sort, sortBy);
            return ResponseEntity.ok(products);
        }
    }
}
