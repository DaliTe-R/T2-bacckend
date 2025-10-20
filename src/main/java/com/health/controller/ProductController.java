package com.health.controller;

import com.health.dto.ProductDTO;
import com.health.service.IProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200") // Para conectar con Angular
public class ProductController {

    @Autowired
    private IProductService productService;

    // GET - Listar todos los productos (Nivel 2: HTTP verbs)
    @GetMapping
    public ResponseEntity<List<EntityModel<ProductDTO>>> getAllProducts() {
        List<ProductDTO> products = productService.findAll();

        // HATEOAS - Nivel 2 Richardson (links en cada recurso)
        List<EntityModel<ProductDTO>> productsWithLinks = products.stream()
                .map(product -> {
                    EntityModel<ProductDTO> resource = EntityModel.of(product);
                    // Link to self
                    resource.add(WebMvcLinkBuilder.linkTo(
                            WebMvcLinkBuilder.methodOn(ProductController.class)
                                    .getProductById(product.getIdProduct())
                    ).withSelfRel());
                    // Link to update
                    resource.add(WebMvcLinkBuilder.linkTo(
                            WebMvcLinkBuilder.methodOn(ProductController.class)
                                    .updateProduct(product.getIdProduct(), product)
                    ).withRel("update"));
                    // Link to delete
                    resource.add(WebMvcLinkBuilder.linkTo(
                            WebMvcLinkBuilder.methodOn(ProductController.class)
                                    .deleteProduct(product.getIdProduct())
                    ).withRel("delete"));
                    return resource;
                })
                .collect(Collectors.toList());

        return new ResponseEntity<>(productsWithLinks, HttpStatus.OK);
    }

    // GET - Obtener producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<ProductDTO>> getProductById(@PathVariable Integer id) {
        ProductDTO product = productService.findById(id);

        // HATEOAS
        EntityModel<ProductDTO> resource = EntityModel.of(product);
        resource.add(WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(ProductController.class)
                        .getProductById(id)
        ).withSelfRel());
        resource.add(WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(ProductController.class)
                        .getAllProducts()
        ).withRel("all-products"));
        resource.add(WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(ProductController.class)
                        .updateProduct(id, product)
        ).withRel("update"));
        resource.add(WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(ProductController.class)
                        .deleteProduct(id)
        ).withRel("delete"));

        return new ResponseEntity<>(resource, HttpStatus.OK);
    }

    // POST - Crear nuevo producto
    @PostMapping
    public ResponseEntity<EntityModel<ProductDTO>> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        ProductDTO savedProduct = productService.save(productDTO);

        // HATEOAS
        EntityModel<ProductDTO> resource = EntityModel.of(savedProduct);
        resource.add(WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(ProductController.class)
                        .getProductById(savedProduct.getIdProduct())
        ).withSelfRel());
        resource.add(WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(ProductController.class)
                        .getAllProducts()
        ).withRel("all-products"));

        return new ResponseEntity<>(resource, HttpStatus.CREATED);
    }

    // PUT - Actualizar producto existente
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<ProductDTO>> updateProduct(
            @PathVariable Integer id,
            @Valid @RequestBody ProductDTO productDTO) {
        ProductDTO updatedProduct = productService.update(id, productDTO);

        // HATEOAS
        EntityModel<ProductDTO> resource = EntityModel.of(updatedProduct);
        resource.add(WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(ProductController.class)
                        .getProductById(id)
        ).withSelfRel());
        resource.add(WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(ProductController.class)
                        .getAllProducts()
        ).withRel("all-products"));

        return new ResponseEntity<>(resource, HttpStatus.OK);
    }

    // DELETE - Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id) {
        productService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content
    }
}