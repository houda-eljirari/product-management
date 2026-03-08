package ma.enset.product_management;

import ma.enset.product_management.entities.Product;
import ma.enset.product_management.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductManagementApplication {
	public static void main(String[] args) {
		SpringApplication.run(ProductManagementApplication.class, args);
	}

	@Bean
	public CommandLineRunner start(ProductRepository productRepository) {
		return args -> {
			productRepository.save(Product.builder()
					.name("Computer")
					.price(5400)
					.quantity(12)
					.build());
			productRepository.save(Product.builder()
					.name("Printer")
					.price(1200)
					.quantity(11)
					.build());
			productRepository.save(Product.builder()
					.name("Smart Phone")
					.price(12000)
					.quantity(33)
					.build());
			productRepository.findAll().forEach(p->{
				System.out.println(p.toString());
			});
		};
	}
}