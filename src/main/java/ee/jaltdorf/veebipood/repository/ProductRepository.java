package ee.jaltdorf.veebipood.repository;

import ee.jaltdorf.veebipood.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//repository -> andmebaasiga suhtlemiseks
public interface ProductRepository extends JpaRepository<Product,Long>{
    Long id(Long id);
    // igas repos on voimalik seda klassi katte saada listina voi uksikuna
    // siin on voimalik:
    // List<Product>
    // Product
    // int
    // boolean
    // void
    Page<Product> findAllByCategoryId(Pageable pageable, Long categoryId);
}
