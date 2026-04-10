package ee.jaltdorf.veebipood.controller;

import ee.jaltdorf.veebipood.entity.Category;
import ee.jaltdorf.veebipood.entity.Product;
import ee.jaltdorf.veebipood.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class CategoryController {

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("categories")
    public List<Category> getCategory(){
        return categoryRepository.findAll();
    }

    // TODO: categories/admin --> kuvatakse koik kategooriad
    // categories --> kuvatakse vaid kategooriad, kellel on moni toode

    @DeleteMapping("categories/{id}")
    public List<Category> deleteCategory(@PathVariable Long id){
        categoryRepository.deleteById(id); //kustutab
        return categoryRepository.findAll(); //siin on uuenenud seis
    }

    @PostMapping("categories")
    public List<Category> addCategory(@RequestBody Category category){
        categoryRepository.save(category); //siin salvestab
        return categoryRepository.findAll(); //siin on uuenenud seis
    }

}
