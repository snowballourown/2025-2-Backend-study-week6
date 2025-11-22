#### 6주차 백엔드 정규스터디 

##### 유효성검사
500 Internal Server Error?

HTTP 주요 상태 코드
* 200 OK 요청이 성공적으로 처리됨
* 201 Created 요청이 성공적으로 처리되어 새로운 리소스가 생성됨
* 404 Not Found 지정한 리소스를 찾을 수 없음
* 500 Internal Server Error 서버 내부 오류로 요청을 처리할 수 없음
* 400 Bad Request 클라이언트의 요청이 잘못되어 서버가 이해하지 못함

5XX -> 어플리케이션 자체에 문제가 발생 or 의도치 않은 예외가 발생
→ 중요한 문제가 터졌다는 의미 → ‘서버 탓'

무조건 500 탓 이면 곤란 -> 

클라이언트의 문제라면?
→ 4xx(Client Error) 상태코드 응답 필요!!


##### 유효성 검사
요청으로 들어오는 데이터가 올바른 형식인지 검사하는 것

Spring: DTO에서 유효성을 검사


‘올바른 형식’에 주목
→ 유효성 검사 = 입력 데이터 형식을 검사
→ 존재하는 member인지 여부 판단 못함. (DB 조회를 통해 판단 필요)

##### 유효성 검사 테스트
잘못된 요청??? 뭘 잘못 입력했지? 

무턱데고 Bad Request 에러를 보내면 뭐가 잘못됐는지 모름 -> 그래서 메시지를 담아서 보내야함


##### 예외 처리
1. Global Exception Handler

공통 예외 처리 핸들러(member, order, product..)
에러 정보 반환용 DTO
AOP(관점 지향 프로그래밍)


2. 커스텀 예외 처리

커스텀 예외 클래스. 근데 이제 RuntimeException을 상속한.
Global Exception Handler에 등록 → 에러 원인 명확히 알 수 있음!



3. 에러메시지 클래스

예외 메시지 문자열 중복 사용됨 → 추가/수정하기 힘들다. 

따라서 변수 = 상수로 정의

##### Global Exception Handler(전역 예외 핸들러)
Spring에서 제공, 예외 종류에 따라 response를 설정 가능.

- Global Exception을 처리 = 스프링 애플리케이션 전역의 모든 에러 처리 방법을 결정



- dto 패키지 내부의 ErrorResponse
= 에러 정보 반환 DTO(Data Transfer Object)

- message 외에 추가 정보가 필요하다면 필드 추가 가능.


GlobalExceptionHandler의 handleUnknownError

@ExceptionHandler(Exception.class) 
Exception 타입 에러 발생? → handleUnknownError 메서드 실행


#### [일반화] 

@ExceptionHandler(A.class)
A 타입 에러 발생?
→ 해당 에러 타입을 다루는 핸들러가 Controller 메서드 대신 Response Body를 생성 & 응답

[handleUnknownError의 Exception.class]

Exception.class: 모든 에러 클래스의 공통 부모


우리가 만든 특정 핸들러에서 처리 못한 예외는
전부 handleUnknownError 메서드가 처리.

- @ControllerAdvice?

모든 컨트롤러에서 발생하는 예외를 중앙에서 처리
= 모든 컨트롤러의 공통 관심사(에러처리)를 별도의 클래스로 분리하여 구현

##### OOP = 핵심 기능을 모듈화

비즈니스 로직을 클래스와 메서드로 구조화

예: 회원 관리, 주문 처리, 상품 관리 등

##### AOP = 부가 기능을 모듈화

여러 클래스에 걸쳐 반복되는 공통 기능을 분리

예: 로깅, 트랜잭션, 보안, 예외 처리 등


## Swagger 
API 문서화
API 사용 설명서 공유

백엔드 API 명세를 문서로 공유
클라이언트(프론트엔드)와 소통/협업 시 API 문서를 공유

1. spring doc 사용 → 
OpenAPI 규격의 API 문서 생성
OpenAPI: API 표준 명세
Swagger UI 사용 → API 문서에 Swagger 디자인 적용



#### API 문서화 작업 위한 어노테이션

@Tag: API 그룹화 (컨트롤러 레벨)
@Operation: API의 요약과 설명 (메서드 레벨)
@ApiResponse: 단일 응답 코드 설명 (메서드 레벨)

















---------------------------
Member

###### 기존 updateInfo의 문제점?
A. 엔티티 계층의 메서드가 두 가지 책임을 가지고 있었음.


##### 도메인 모델 책임: 데이터와 도메인 로직 (값 설정)

비즈니스 로직 책임: "어떤 필드를 업데이트할지 결정" 
(null 체크를 통한 조건부 업데이트)








###### postman으로 테스트 PRODUCT
![alt text](image-1.png)


###### Swagger UI 확인 스크린샷
![alt text](image.png)