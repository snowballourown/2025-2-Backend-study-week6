package com.example.shop.member.common.message;

public class ErrorMessage {


    // 상수를 해놓는것 은 좋지 않음
    // Member 관련 에러 메세지
    public static final String MEMBER_NOT_FOUND = "회원을 찾을 수 없습니다.";
    public static final String MEMBER_ALREADY_EXIST = "이미 존재하는 로그인 아이디입니다";

    // Product 관련 에러 메세지
    public static final String PRODUCT_NOT_FOUND = "상품을 찾을 수 없습니다.";
    public static final String PRODUCT_ALREADY_EXIST = "이미 존재하는 상품입니다";
    public static final String PRODUCT_NEGATIVE_NOT = " 음수이면 안됍니다 ";


    // Order 관련 에러 메세지
    public static final String ORDER_NOT_FOUND = "주문을 찾을 수 없습니다.";
    public static final String ORDER_ALREADY_EXIST = "이미 존재하는 주문입니다";


    // DTO
    public static final String LOGIN_ID_NOT_NULL = "로그인 아이디는 필수입니다. ";
    public static final String LOGIN_ID_SIZE = "로그인 아이디는 4자이상 20자이하입니다. ";

    //Product DTO
    public static final String NAME_NOT_NULL = "상품 이름은 필수입니다. ";
    public static final String PRICE_NOT_NULL = "가격은 필수입니다. ";
    public static final String QUANTITY_NOT_NULL = "수량은 필수입니다. ";

}
