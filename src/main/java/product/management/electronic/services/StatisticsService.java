package product.management.electronic.services;

import product.management.electronic.dto.Statistics.Revenue.ProductSalesDto;
import product.management.electronic.dto.Statistics.Revenue.RevenueByDateDto;

import java.time.LocalDate;
import java.util.List;

public interface StatisticsService {
    List<ProductSalesDto> getTopSellingProducts(LocalDate startDate, LocalDate endDate);
    List<RevenueByDateDto> getRevenueByDate(LocalDate nowDay);
}
