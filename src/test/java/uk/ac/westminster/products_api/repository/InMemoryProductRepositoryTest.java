package uk.ac.westminster.products_api.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp(){
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
        Product saved = repository.save(notes);
        assertNotNull(saved.getId());
        assertSame(notes, repository.findById(saved.getId()).get());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist(){
        Optional<Product> result = repository.findById(99L);

        assertSame(Optional.empty(), result);
    }

    @Test
    void shouldDeleteProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
        Product saved = repository.save(notes);

        repository.delete(saved.getId());

        Optional<Product> result = repository.findById(saved.getId());
        assertTrue(result.isEmpty());
    }

}