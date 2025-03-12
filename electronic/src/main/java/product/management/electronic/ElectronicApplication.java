package product.management.electronic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("product.management.electronic.Entity")
public class ElectronicApplication {

	public static void main(String[] args) {
		SpringApplication.run(ElectronicApplication.class, args);
	}
}
