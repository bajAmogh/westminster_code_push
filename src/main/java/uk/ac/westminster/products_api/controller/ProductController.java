package uk.ac.westminster.products_api.controller;

import io.swagger.v3.oas.annotations.Operation;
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

    @Operation(summary = "gives a list of all the products")
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.findAll();
    }

    @Operation(summary = "gives the product by id",
        description = "returns 404 Not found error when product with id is not present")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @Operation(summary = "saves the product",
        description = "return error when price of the product is <0")
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product){
        return productService.addProduct(product);
    }

    @Operation(summary = "deletes the product by id",
        description = "returns 404 Not found error when product with id is not present")
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

}
