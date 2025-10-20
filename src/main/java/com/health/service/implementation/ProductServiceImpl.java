package com.health.service.implementation;

import com.health.dto.ProductDTO;
import com.health.model.Category;
import com.health.model.Family;
import com.health.model.Laboratory;
import com.health.model.Product;
import com.health.repository.CategoryRepository;
import com.health.repository.FamilyRepository;
import com.health.repository.LaboratoryRepository;
import com.health.repository.ProductRepository;
import com.health.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private FamilyRepository familyRepository;

    @Autowired
    private LaboratoryRepository laboratoryRepository;

    // Convertir Entity a DTO
    private ProductDTO convertToDTO(Product product) {
        return new ProductDTO(
                product.getIdProduct(),
                product.getName(),
                product.getDescription(),
                product.getPresentation(),
                product.getUnitPrice(),
                product.getStock(),
                product.getExpired(),
                product.getCategory().getIdCategory(),
                product.getCategory().getName(),
                product.getFamily().getIdFamily(),
                product.getFamily().getName(),
                product.getLaboratory().getIdLaboratory(),
                product.getLaboratory().getName()
        );
    }

    // Convertir DTO a Entity
    private Product convertToEntity(ProductDTO productDTO) {
        Product product = new Product();
        product.setIdProduct(productDTO.getIdProduct());
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPresentation(productDTO.getPresentation());
        product.setUnitPrice(productDTO.getUnitPrice());
        product.setStock(productDTO.getStock());
        product.setExpired(productDTO.getExpired());

        // Buscar las entidades relacionadas - ✅ NOMBRES CORRECTOS
        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
        Family family = familyRepository.findById(productDTO.getFamilyId())  // ✅ findById
                .orElseThrow(() -> new RuntimeException("Familia no encontrada"));
        Laboratory laboratory = laboratoryRepository.findById(productDTO.getLaboratoryId())  // ✅ findById
                .orElseThrow(() -> new RuntimeException("Laboratorio no encontrado"));

        product.setCategory(category);
        product.setFamily(family);
        product.setLaboratory(laboratory);

        return product;
    }

    @Override
    public List<ProductDTO> findAll() {
        return productRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO findById(Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        return convertToDTO(product);
    }

    @Override
    public ProductDTO save(ProductDTO productDTO) {
        Product product = convertToEntity(productDTO);
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    @Override
    public ProductDTO update(Integer id, ProductDTO productDTO) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));

        // Actualizar campos
        existingProduct.setName(productDTO.getName());
        existingProduct.setDescription(productDTO.getDescription());
        existingProduct.setPresentation(productDTO.getPresentation());
        existingProduct.setUnitPrice(productDTO.getUnitPrice());
        existingProduct.setStock(productDTO.getStock());
        existingProduct.setExpired(productDTO.getExpired());

        // Actualizar relaciones
        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        Family family = familyRepository.findById(productDTO.getFamilyId())
                .orElseThrow(() -> new RuntimeException("Familia no encontrada"));
        Laboratory laboratory = laboratoryRepository.findById(productDTO.getLaboratoryId()) // ✅ minúscula
                .orElseThrow(() -> new RuntimeException("Laboratorio no encontrado"));

        existingProduct.setCategory(category);
        existingProduct.setFamily(family);
        existingProduct.setLaboratory(laboratory); // ✅ minúscula

        Product updatedProduct = productRepository.save(existingProduct);
        return convertToDTO(updatedProduct);
    }

    @Override
    public void delete(Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        productRepository.delete(product);
    }
}