package net.fz.glsidensetspringmvc;

import net.fz.glsidensetspringmvc.entities.Product;
import net.fz.glsidensetspringmvc.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;


//@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
@SpringBootApplication
public class GlsidEnsetSpringMvcApplication {
    public static void main(String[] args) {
        System.out.println("GlsidEnsetSpringMvcApplication");
       SpringApplication.run(GlsidEnsetSpringMvcApplication.class, args);
    }

    @Bean
    public CommandLineRunner init(ProductRepository productRepository) {
           return args -> {
               productRepository.save(Product.builder()
                               .name("Computer")
                               .price(5400)
                               .quantity(12)
                       .build());
               productRepository.save(Product.builder()
                       .name("Printer")
                       .price(5300)
                       .quantity(12)
                       .build());
               productRepository.save(Product.builder()
                       .name("Smartphone")
                       .price(12000)
                       .quantity(12)
                       .build());
               productRepository.findAll().forEach(p->{System.out.println(p.toString());});
           };
    }
}
