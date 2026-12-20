package uk.ac.westminster.products_api.controller;

import org.springframework.web.bind.annotation.*;
import uk.ac.westminster.products_api.service.ProductService;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.findAll();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.findById(id);
    }

//    This is a temporary fix and that is fine — read the box below
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product){
        return productService.addProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

}
