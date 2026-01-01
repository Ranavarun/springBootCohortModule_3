package com.coadingshuttle.jpa.tutorial.jpaTuts.Controller;


import com.coadingshuttle.jpa.tutorial.jpaTuts.Repository.ProductRepository;
import com.coadingshuttle.jpa.tutorial.jpaTuts.entity.ProductEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final int Page_Size = 5;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    @GetMapping
    public List<ProductEntity> getAllProduct(@RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "1") Integer pageNumber){
//       return productRepository.findBy(Sort.by(Sort.Direction.DESC,sortBy,"price"));
        Pageable pageable = PageRequest.of(pageNumber,Page_Size);
    return productRepository.findAll(pageable).getContent();


    }
}
