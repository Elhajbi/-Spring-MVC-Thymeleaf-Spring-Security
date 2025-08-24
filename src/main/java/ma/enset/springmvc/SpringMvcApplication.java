package ma.enset.springmvc;

import ma.enset.springmvc.entities.Product;
import ma.enset.springmvc.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;
//@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
@SpringBootApplication
public class SpringMvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringMvcApplication.class, args);
    }
    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("Printer").quantity(10).price(1200).build());
            productRepository.save(Product.builder()
                    .name("Smart Phone").quantity(18).price(5000).build());
            productRepository.save(Product.builder()
                    .name("Computer").quantity(50).price(19000).build());

            productRepository.findAll().forEach(p->{
                System.out.println(p.toString());
            });
        };
    } }
