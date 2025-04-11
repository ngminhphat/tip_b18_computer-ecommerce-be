package product.management.electronic.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import product.management.electronic.dto.Order.OrderItemDto;
import product.management.electronic.dto.Statistics.Revenue.ProductSalesDto;
import product.management.electronic.entities.Order;
import product.management.electronic.entities.OrderItem;
import product.management.electronic.enums.OrderStatus;
import product.management.electronic.enums.PaymentStatus;
import product.management.electronic.mapper.OrderMapper;
import product.management.electronic.mapper.StatisticsMapper;
import product.management.electronic.repository.StatisticsRepository;
import product.management.electronic.services.StatisticsService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatisticsServiceImpl implements StatisticsService {
    private final OrderMapper orderMapper;
    private final StatisticsRepository statisticsRepository;
    private final StatisticsMapper statisticsMapper;

    @Override
    public List<ProductSalesDto> getTopSellingProducts(LocalDate startDate, LocalDate endDate) {
        List<Order> orders = statisticsRepository.findByCreatedAtBetweenAndOrderStatusAndPaymentStatus(
                startDate.atStartOfDay(),
                endDate.atTime(LocalTime.MAX),
                OrderStatus.COMPLETED,
                PaymentStatus.PAID
        );

        Map<String, ProductSalesDto> productSalesMap = new HashMap<>();

        for (Order order : orders) {
            for (OrderItem item : order.getOrderDetails()) {
                OrderItemDto itemDto = orderMapper.mapToDto(item);
                String productIdStr = item.getProduct().getId().toString();
                productSalesMap.compute(productIdStr, (id, existing) -> {
                    if (existing == null) {
                        return new ProductSalesDto(
                                item.getProduct().getId(),
                                itemDto.getProductName(),
                                itemDto.getThumbnail(),
                                itemDto.getQuantity(),
                                itemDto.getTotalPrice()
                        );

                    } else {
                        existing.setQuantitySold(existing.getQuantitySold() + itemDto.getQuantity());
                        existing.setTotalRevenue(existing.getTotalRevenue() + itemDto.getTotalPrice());

                        return existing;
                    }
                });
            }
        }
        return productSalesMap.values().stream()
                .sorted(Comparator.comparing(ProductSalesDto::getQuantitySold).reversed())
                .toList();
    }
}