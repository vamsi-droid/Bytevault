package com.bytevault.productservice.config;

import com.bytevault.productservice.entity.Product;
import com.bytevault.productservice.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Fills an empty catalog with sample products when SEED_DEMO_DATA=true (set
 * on the hosted deployment, which starts with an empty database). Off by
 * default, so a local database is never touched. Enable it on only one
 * product-service instance so two instances don't seed at the same time.
 */
@Component
public class DemoCatalogSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoCatalogSeeder.class);

    private final ProductRepository productRepository;
    private final boolean enabled;

    public DemoCatalogSeeder(ProductRepository productRepository,
                             @Value("${SEED_DEMO_DATA:false}") boolean enabled) {
        this.productRepository = productRepository;
        this.enabled = enabled;
    }

    @Override
    public void run(String... args) {
        if (!enabled || productRepository.count() > 0) {
            return;
        }
        List<Product> products = List.of(
                new Product("Spring Boot Microservices Handbook", new BigDecimal("499.00"), "PDF"),
                new Product("Java 17 Complete Reference", new BigDecimal("649.00"), "EPUB"),
                new Product("System Design Interview Notes", new BigDecimal("349.00"), "PDF"),
                new Product("Docker & Kubernetes Video Course", new BigDecimal("1299.00"), "MP4"),
                new Product("Pro Code Editor License Key (1 year)", new BigDecimal("2499.00"), "LICENSE_KEY"),
                new Product("React UI Component Kit", new BigDecimal("799.00"), "ZIP"),
                new Product("Data Structures & Algorithms Masterclass", new BigDecimal("999.00"), "MP4"),
                new Product("Lo-fi Coding Music Pack", new BigDecimal("199.00"), "MP3"),
                new Product("Minimal Developer Icon Set", new BigDecimal("299.00"), "PNG"),
                new Product("REST API Design Cheat Sheet", new BigDecimal("149.00"), "PDF"));
        productRepository.saveAll(products);
        log.info("Seeded {} demo products", products.size());
    }
}
