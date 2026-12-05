package com.example.ecommerce.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.ecommerce.dto.ProductRequestDto;
import com.example.ecommerce.dto.ProductResponseDto;
import com.example.ecommerce.entity.Category;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.CategoryRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.service.impl.ProductServiceImp;
@Service
public class ProductService implements ProductServiceImp {
	@Autowired
	private ProductRepository productrepository;
	
	@Autowired
	private CategoryRepository categoryrepository ;

	// note :this topic i have to study again
	@Override
	public String addproduct(ProductRequestDto productrequestdto,
	                         MultipartFile image) throws IOException {

	    // Create Product object
	    Product product = new Product();

	    // Set Product details
	    product.setName(productrequestdto.getName());
	    product.setDescription(productrequestdto.getDescription());
	    product.setPrice(productrequestdto.getPrice());
	    product.setStock(productrequestdto.getStock());
	    product.setCreatedat(LocalDateTime.now());
	    product.setUpdatedat(LocalDateTime.now());

	    // Find Category by ID
	    Category category = categoryrepository
	            .findById(productrequestdto.getCategoryid())
	            .orElseThrow(() -> new RuntimeException("Category Not Found"));

	    // Set Category
	    product.setCategoryid(category);

	    // Save image into uploads folder and set path in database
	    product.setImageurl(saveImage(image));

	    // Save product first to generate Product ID
	    Product saved = productrepository.save(product);

	    // Generate Product Code
	    String code = String.format("P_%03d", saved.getProductid());

	    // Set Product Code
	    saved.setProductcode(code);

	    // Save again to update Product Code
	    productrepository.save(saved);

	    return "Product Saved Successfully";
	}

	@Override
	public Page<ProductResponseDto> getproduct(int page, int size) {
		
		Pageable pageable = PageRequest.of(page, size);
		
		Page<Product> products = productrepository.findAll(pageable);
		return products.map(product ->{
			ProductResponseDto productresponsedto = new ProductResponseDto();
			productresponsedto.setName(product.getName());
			productresponsedto.setDescription(product.getDescription());
			productresponsedto.setPrice(product.getPrice());
			productresponsedto.setStock(product.getStock());
			productresponsedto.setImageurl(product.getImageurl());
			
			return productresponsedto;	
		});
		
	
		
		
	}

	@Override
	public List<ProductResponseDto> searchproduct(String name) {
		List<Product> products=  productrepository.findByNameContainingIgnoreCase(name);
		
		List<ProductResponseDto> produc = new ArrayList<>();
		
		for(Product product :products ) {
			
			ProductResponseDto dto = new ProductResponseDto();
			
		    
	        dto.setName(product.getName());
	        dto.setDescription(product.getDescription());
	        dto.setPrice(product.getPrice());
	        dto.setStock(product.getStock());
	        dto.setImageurl(product.getImageurl());
			
	        produc.add(dto);
		}
		
		
		return produc;
	}

	@Override
	public List<ProductResponseDto> filterbyrange(Double min, Double max) {
		List<Product> products = productrepository.findByPriceBetween(min, max);
		
		List<ProductResponseDto> dto = new ArrayList<>();
		
		for(Product product : products) {
			
			ProductResponseDto prdto = new ProductResponseDto();
			
			
			    prdto.setName(product.getName());
			    prdto.setDescription(product.getDescription());
			    prdto.setPrice(product.getPrice());
			    prdto.setStock(product.getStock());
			    prdto.setImageurl(product.getImageurl());
			    
			    dto.add(prdto);
			    
			
			
		}
		
		return dto;
	}

	@Override
	public ProductResponseDto getproductbyid(Long id) {
		
		Product product = productrepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not Found"));
		ProductResponseDto productresponcedto = new ProductResponseDto();
		
		productresponcedto.setName(product.getName());
		productresponcedto.setDescription(product.getDescription());
		productresponcedto.setPrice(product.getPrice());
		productresponcedto.setStock(product.getStock());
		productresponcedto.setImageurl(product.getImageurl());
		
		
		return productresponcedto;
	}

	@Override
	public String updateproductbyid(Long id, ProductRequestDto productrequestdto, MultipartFile image) throws IOException {
		
		Product product = productrepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
		
		
	    product.setName(productrequestdto.getName());
	    product.setDescription(productrequestdto.getDescription());
	    product.setPrice(productrequestdto.getPrice());
	    product.setStock(productrequestdto.getStock());
	    product.setUpdatedat(LocalDateTime.now());
	    
	    if(image != null && !image.isEmpty()) {	
	    	product.setImageurl(saveImage(image));
	    }
	    productrepository.save(product);
	    
		return "updated sucessfully";
	}

	@Override
	public String deleteproductbyid(Long id) {
		productrepository.deleteById(id);
		return "deleted by sucessfully";
	}

	@Override
	public Page<ProductResponseDto> filterdata(String name, int price, Long categoryid, int page, int size) {
		
		Pageable pageable = PageRequest.of(page, size);
		
		Page<Product> role = productrepository.filterproducts(name, price, categoryid, pageable);
		return role.map(product -> {
			
			ProductResponseDto productresponsedto = new ProductResponseDto();
			productresponsedto.setName(product.getName());
			productresponsedto.setDescription(product.getDescription());
			productresponsedto.setPrice(product.getPrice());
			productresponsedto.setStock(product.getStock());
			productresponsedto.setImageurl(product.getImageurl());
			
			return productresponsedto;
			
		});
				
				
		
	}

	private String saveImage(MultipartFile image) throws IOException {
		String rawName = image.getOriginalFilename();
		if (rawName == null || rawName.isBlank()) {
			throw new IllegalArgumentException("Invalid image filename");
		}
		String filename = Paths.get(rawName).getFileName().toString();
		Path uploadPath = Paths.get("uploads").toAbsolutePath().normalize();
		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}
		Path targetPath = uploadPath.resolve(filename).normalize();
		if (!targetPath.startsWith(uploadPath)) {
			throw new IllegalArgumentException("Invalid image path");
		}
		Files.copy(image.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
		return "uploads/" + filename;
	}
	
	
	


	
	

	
	

}
