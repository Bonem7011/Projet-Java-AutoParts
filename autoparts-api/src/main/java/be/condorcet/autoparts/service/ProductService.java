package be.condorcet.autoparts.service;

import be.condorcet.autoparts.model.Product;
import be.condorcet.autoparts.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product createProduct(Product product) {
        return repository.save(product);
    }
    
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }
}