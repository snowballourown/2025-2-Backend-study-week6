package com.example.shop.order;


import com.example.shop.order.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
// 매서드 반환값 -> HTTP본문에 반환값을  작성하게해주는 어노테이션
@RequiredArgsConstructor // 모든 필드값을 파라미터로 받는 생성자를 생서자를 생성
// @NoArgsConstructor //parameter가 없는 default 생성자를  생성하는 언노에티션
@RequestMapping("/orders") //공통된 end point생략가능
@Tag(name = "주문관리", description = "주문 CRUD API")
public class OrderController {

    private final OrderService orderService;

    @PostMapping // 오더 정보 등록
    @Operation(summary = "주문 생성", description = "새로운 주문을 등록한다.")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(유효성 검사 실패 또는 중복된 상품이름)")
    public ResponseEntity<Void> createOrder(@RequestBody Order request) {
        // @RequestBody : request 요청을 받을때 내용안에 json 형식으로 메세지를 받을텐데 json -> 객체로 변환 하는 어노테이션
        Long orderId = orderService.createOrder(request);
        return ResponseEntity.created(URI.create("/order/")).build();
    }


    @GetMapping //상품 목록 조회
    @Operation(summary = "전체 주문 조회 ", description = "주문들을 조회한다.")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(유효성 검사 실패 또는 중복된 상품이름)")
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> products = orderService.getAllOrders();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{orderId}") //개별 상품 정보 상세 조회
    @Operation(summary = "주문 조회", description = "주문 1개를 조회한다")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(해당주문 없음)")
    public ResponseEntity<Order> getOrder(@PathVariable Long orderId) {
        Order member = orderService.getOrderById(orderId);
        return ResponseEntity.ok(member);    }


    @DeleteMapping("/{orderId}") //상품 삭제
    @Operation(summary = "주문 삭제", description = "주문를 삭제한다")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(해당주문 없음)")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();//
    }

}
