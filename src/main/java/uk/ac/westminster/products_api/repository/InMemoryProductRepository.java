package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository(){
        save(new DigitalProduct(
                nextId++, "E-book", 19.99, "download/e-book.pdf", 2.4
        ));

        save(new PhysicalProduct(
                nextId++, "mouse", 49.99, 0.3, "2x3x5cm"
        ));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<Product>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product save(Product product) {
        if(product.getId() == null){
            product.setId(nextId++);
        }

        store.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
