package order_management_system.product_services.dto;

import java.math.BigDecimal;

public record ProductResponse(
		Long id,
		String name,
		String description,
		BigDecimal price,
		Integer stockQuantity) {
}
