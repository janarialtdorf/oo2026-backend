package ee.jaltdorf.veebipood.controller;

import ee.jaltdorf.veebipood.entity.Product;
import ee.jaltdorf.veebipood.repository.ProductRepository;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins= "*") // turvaviga *, paris arenduses seda ei teeks
// @CrossOrigins(origins= "http://localhost:5173")
// @CrossOrigins(origins= "http://www.arvutitark.ee") selline oleks paris arenduses, kui domeen on ostetud
@RestController
public class ProductController {

    //localhost:8080/products
    //application.properties server.port=5050

    /*    @GetMapping("products")
    public String Helloworld(){
        return "Hello world";
    }*/

    @Autowired
    private ProductRepository productRepository;

    // localhost:5050/products?page=0&size=4&sort=price,asc
    @GetMapping("products")
    public Page<@NonNull Product> getProducts(Pageable pageable, @RequestParam(required = false) Long activeCategoryId){
        if (activeCategoryId == null || activeCategoryId == 0){
            return productRepository.findAll(pageable);
        } else {
            return productRepository.findAllByCategoryId(pageable, activeCategoryId);
        }
    }

    @GetMapping("products/admin")
    public List<Product> getAdminProducts(){
        return productRepository.findAll();
    }

    @GetMapping("products/{id}")
    public Product getOneProducts(@PathVariable Long id){
        return productRepository.findById(id).orElseThrow();
    }

    @DeleteMapping("products/{id}")
    public List<Product> deleteProduct(@PathVariable Long id){
        productRepository.deleteById(id); //kustutab
        return productRepository.findAll(); //siin on uuenenud seis
    }

    @PostMapping("products")
    public List<Product> addProduct(@RequestBody Product product){
        if (product.getId() != null){
            throw new RuntimeException("Cannot add with ID");
        }
        productRepository.save(product); //siin salvestab
        return productRepository.findAll(); //siin on uuenenud seis
    }

    @PutMapping("products")
    public List<Product> editProduct(@RequestBody Product product){
        //file settings -> plugins -> lombok -> install
        if (product.getId() == null){
            throw new RuntimeException("Cannot edit without ID");
        }
        if (!productRepository.existsById(product.getId())){
            throw new RuntimeException("Product ID doesn't exist");
        }
        productRepository.save(product); //siin salvestab
        return productRepository.findAll(); //siin on uuenenud seis
    }

}
