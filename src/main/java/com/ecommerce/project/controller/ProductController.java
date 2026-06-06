package com.ecommerce.project.controller;

import com.ecommerce.project.config.AppConstants;
import com.ecommerce.project.model.Product;
import com.ecommerce.project.payload.ProductDTO;
import com.ecommerce.project.payload.ProductResponse;
import com.ecommerce.project.service.CategoryService;
import com.ecommerce.project.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/admin/categories/{categoryId}/product")
    public ResponseEntity<ProductDTO> addProduct(@Valid
            @RequestBody ProductDTO productDTO,
    @PathVariable Long categoryId) {
        ProductDTO savedproductDTO = productService.addProduct(categoryId, productDTO);
        return new ResponseEntity<>(savedproductDTO,HttpStatus.CREATED);
    }

    @GetMapping("/admin/products")
    public ResponseEntity<ProductResponse> getAllProducts(
            @RequestParam (name = "pageNumber" , defaultValue = AppConstants.PAGE_NUMBER ,required = false) Integer pageNumber,
            @RequestParam (name = "pageSize", defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
            @RequestParam (name = "sortBy", defaultValue = AppConstants.SORT_Products_BY,required = false) String sortBy,
            @RequestParam (name = "sortOrder", defaultValue = AppConstants.SORT_DIR,required = false) String sortOrder
    ) {
        ProductResponse productResponse =productService.getAllProducts(pageNumber, pageSize ,sortBy,sortOrder);
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }

    @GetMapping("/public/categories/{categoryId}/product")
    public ResponseEntity<ProductResponse> getProductByCategory(@PathVariable Long categoryId,
     @RequestParam (name = "pageNumber" , defaultValue = AppConstants.PAGE_NUMBER ,required = false) Integer pageNumber,
                                                                @RequestParam (name = "pageSize", defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
                                                                @RequestParam (name = "sortBy", defaultValue = AppConstants.SORT_Products_BY,required = false) String sortBy,
                                                                @RequestParam (name = "sortOrder", defaultValue = AppConstants.SORT_DIR,required = false) String sortOrder) {
        ProductResponse productResponse = productService.searchBYCategory(categoryId,pageNumber, pageSize ,sortBy,sortOrder);
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }

    @GetMapping("/public/product/keyword/{keyword}")
    public ResponseEntity<ProductResponse> getProductByKeyword(@PathVariable String keyword, @RequestParam (name = "pageNumber" , defaultValue = AppConstants.PAGE_NUMBER ,required = false) Integer pageNumber,
                                                               @RequestParam (name = "pageSize", defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
                                                               @RequestParam (name = "sortBy", defaultValue = AppConstants.SORT_Products_BY,required = false) String sortBy,
                                                               @RequestParam (name = "sortOrder", defaultValue = AppConstants.SORT_DIR,required = false) String sortOrder) {
        ProductResponse productResponse =productService.searchProductByKeyword(keyword,pageNumber, pageSize ,sortBy,sortOrder );
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }

    @PutMapping("/public/products/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(@RequestBody ProductDTO productDTO,
                                                    @PathVariable Long productId ) {

       ProductDTO updatedProduct = productService.updateProduct(productDTO,productId);
       return new ResponseEntity<>(updatedProduct,HttpStatus.OK);

    }

    @DeleteMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDTO> deleteProduct(
            @PathVariable Long productId) {
        ProductDTO product = productService.deleteProduct(productId);
        return new ResponseEntity<>(product,HttpStatus.OK);

    }
    @PutMapping("/products/{productId}/image")
    public ResponseEntity<ProductDTO> updateProductImage(@PathVariable Long productId,
                                                         @RequestParam("image") MultipartFile image) throws IOException {
        ProductDTO updatedProduct = productService.updateProductImage(productId, image);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }
}
