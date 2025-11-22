package com.example.shop.product;


import com.example.shop.product.dto.ProductCreateRequest;
import com.example.shop.product.dto.ProductUpdateRequest;
import com.example.shop.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;



@RestController
// 매서드 반환값 -> HTTP본문에 반환값을  작성하게해주는 어노테이션
@RequiredArgsConstructor // 모든 필드값을 파라미터로 받는 생성자를 생서자를 생성
// @NoArgsConstructor //parameter가 없는 default 생성자를  생성하는 언노에티션
@RequestMapping("/products") //공통된 end point생략가능
@Tag(name = "상품관리", description = "상품 CRUD API")
public class ProductController {

    private final ProductService productService;

    @PostMapping // 상품 정보 등록
    @Operation(summary = "상품 생성", description = "새로운 상품을 등록한다.")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(유효성 검사 실패 또는 중복된 상품이름)")
    public ResponseEntity<Void> createProduct(@RequestBody @Valid ProductCreateRequest request) {
        // @RequestBody : request 요청을 받을때 내용안에 json 형식으로 메세지를 받을텐데 json -> 객체로 변환 하는 어노테이션
        Long productId = productService.createProduct(request);
        return ResponseEntity.created(URI.create("/product/")).build();
    }


    @GetMapping //상품 목록 조회
    @Operation(summary = "상품 전체 조회", description = "모든 상품을 조회한다")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{Id}") //개별 상품 정보 상세 조회
    @Operation(summary = "상품 조회", description = "1개의 상품을 조회한다")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(존재하지않음)")
    public ResponseEntity<Product> getProduct(@PathVariable Long Id) {
        Product product = productService.getProductById(Id);
        return ResponseEntity.ok(product);    }

    @PatchMapping("/{Id}")//상품 정보 수정
    @Operation(summary = "상품 정보수정", description = "1개의 상품을 수정한다")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(존재하지않음)")
    public ResponseEntity<Void> updateProduct(
            @PathVariable Long Id,
            @RequestBody ProductUpdateRequest request)
    {
        productService.updateProduct(Id, request);
        return ResponseEntity.ok().build();    }

    @DeleteMapping("/{productId}")//상품 삭제
    @Operation(summary = "상품 삭제", description = "1개의 상품을 삭제한다")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(존재하지않음)")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long Id) {
        productService.deleteProduct(Id);
        return ResponseEntity.noContent().build();//
    }

}

