package product.management.electronic.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import product.management.electronic.dto.ProductDto;
import product.management.electronic.entities.Product;
import product.management.electronic.mapper.ProductMapper;
import product.management.electronic.repository.ProductRepository;
import product.management.electronic.services.ProductService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductDto> getProducts(int page, int size, boolean sort, String sortBy) {
        Pageable pageable;
        if (sort) {
            Sort sorting = Sort.by(sortBy).descending();
            pageable = PageRequest.of(page, size, sorting);
        } else {
            pageable = PageRequest.of(page, size);
        }
        return productMapper.toDtoList(productRepository.findAll(pageable).getContent());
    }

    @Override
    public List<ProductDto> getByName(String name, int page, int size, boolean sort, String sortBy) {
        Pageable pageable;
        if (sort) {
            Sort sorting = Sort.by(sortBy).descending();
            pageable = PageRequest.of(page, size, sorting);
        } else {
            pageable = PageRequest.of(page, size);
        }
        List<Product> products = productRepository.findByNameContaining(name, pageable)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return productMapper.toDtoList(products);
    }
}
