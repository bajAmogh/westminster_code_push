package uk.ac.westminster.products_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private final DigitalProduct eBook = new DigitalProduct(1L, "eBook", 5.55, "/ebook", 4.3);

    private final PhysicalProduct mouse = new PhysicalProduct(2L, "mouse", 4.44, 0.2, "2x2x4");

    @Test
    void shouldReturnAllProducts(){
        when(productRepository.findAll()).thenReturn(List.of(eBook,mouse));

        List<Product> result = productService.findAll();

        assertEquals(2, result.size());
        assertEquals("eBook", result.getFirst().getName());
    }

    @Test
    void shouldReturnProductById(){
        when(productRepository.findById(1L)).thenReturn(Optional.of(eBook));

        Product product = productService.findById(1L);

        assertEquals("eBook", product.getName());
        assertEquals(5.55, product.getPrice());
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound(){
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, ()-> productService.findById(99L));
    }

    @Test
    void shouldSaveNewProduct(){
        DigitalProduct notes = new DigitalProduct(null, "notes", 6.99, "/notes", 5.4);

        when(productRepository.save(notes)).thenReturn(notes);

        Product product = productService.addProduct(notes);

        verify(productRepository).save(notes);
        assertEquals("notes", product.getName());
    }

    @Test
    void shouldDeleteProductWhenFound(){
        when(productRepository.findById(1L)).thenReturn(Optional.of(eBook));

        productService.deleteProduct(1L);

        verify(productRepository).delete(1L);
    }

    @Test
    void shouldNotDeleteWhenProductMissing(){
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, ()->productService.deleteProduct(99L));

        verify(productRepository, never()).delete(99L);
    }
}