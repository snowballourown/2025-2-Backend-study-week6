package com.example.shop.member.dto;


import com.example.shop.member.common.message.ErrorMessage;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class MemberCreateRequest {

    @NotNull(message = ErrorMessage.LOGIN_ID_NOT_NULL)
    @Size(min = 4, max = 20, message = ErrorMessage.LOGIN_ID_SIZE)
    private String loginId;

    @NotNull(message = "비밀번호는 필수입니다.")
    @Size(min = 4, max = 20, message = "비밀번호는 8자이상 20자이하 입니다")
    private String password;

    @NotNull(message = "전화번호는 필수입니다.")
    private String phoneNumber;

    @NotNull(message = "주소는 필수입니다.")
    @Size(min = 1, max = 255, message = "주소는 1자이상 255자이하 입니다")
    private String address;

    public MemberCreateRequest(String loginId, String password, String phoneNumber, String address) {
        this.loginId = loginId;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
}
