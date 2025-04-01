
package product.management.electronic.controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.AddProductDto;
import product.management.electronic.dto.ProductDto;
import product.management.electronic.mapper.ProductMapper;
import product.management.electronic.response.ApiResponse;
import product.management.electronic.services.ProductService;

import static product.management.electronic.constants.MessageConstant.ITEM_CREATED_SUCCESS;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    @Autowired
    public ProductController(ProductService productService, ProductMapper productMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
    }
    @Operation(summary = "Add new product")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addProduct(@RequestBody AddProductDto addProductDto) {
        productService.addProduct(addProductDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(HttpStatus.CREATED.value(), ITEM_CREATED_SUCCESS));
    }
}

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

