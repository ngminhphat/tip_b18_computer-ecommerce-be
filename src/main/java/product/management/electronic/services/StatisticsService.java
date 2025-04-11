package product.management.electronic.services;

import product.management.electronic.dto.Statistics.Revenue.ProductSalesDto;

import java.time.LocalDate;
import java.util.List;

public interface StatisticsService {
    List<ProductSalesDto> getTopSellingProducts(LocalDate startDate, LocalDate endDate);
}
