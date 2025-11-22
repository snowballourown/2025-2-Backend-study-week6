package com.example.shop.bean;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration //이 어노테이션을 붙이면 spring 설정 정보라고 인식
@ComponentScan // @component라고 붙은 클래스들을 bean으로 자동으로 등록하라고 명령한것
class TestConfig {


    MyBean myBean() {
        return new MyBean();
    }
}