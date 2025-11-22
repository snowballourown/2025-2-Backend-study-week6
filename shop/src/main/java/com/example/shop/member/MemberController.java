package com.example.shop.member;


import com.example.shop.member.dto.MemberCreateRequest;
import com.example.shop.member.dto.MemberUpdateRequest;
import com.example.shop.member.service.MemberServiceImple;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
// 매서드 반환값 -> HTTP본문에 반환값을  작성하게해주는 어노테이션
@RequiredArgsConstructor // 모든 필드값을 파라미터로 받는 생성자를 생서자를 생성
// @NoArgsConstructor //parameter가 없는 default 생성자를  생성하는 언노에티션
@RequestMapping("/members") //공통된 end point생략가능
@Tag(name = "회원관리", description = "회원 CRUD API")
public class MemberController {

    private final MemberServiceImple memberService;

    @PostMapping
    @Operation(summary = "회원 생성", description = "새로운 회원을 등록한다.")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(유효성 검사 실패 또는 중복된 로그인 아이디)")//내보내엘떼 어떤응답을 내보내는지 응답을 적어주는것임
    public ResponseEntity<Void> createMember(@RequestBody @Valid MemberCreateRequest request) {
        // @RequestBody : request 요청을 받을때 내용안에 json 형식으로 메세지를 받을텐데 json -> 객체로 변환 하는 어노테이션
        Long memberId = memberService.createMember(request);
        return ResponseEntity.created(URI.create("/member/")).build();
    }


    @GetMapping
    @Operation(summary = "전체 회원 조회", description = "모든 회원을 조회한다")
    public ResponseEntity<List<Member>> getAllMembers() {
        //Service 계층에서 회원 목록을 가져온
        List<Member> members = memberService.getAllMembers();
        return ResponseEntity.ok(members);
    }

    @Operation(summary = "회원조회", description = "1명의 회원을 조회한다")
    @GetMapping("/{memberId}")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(존재하지않은회원)")
    public ResponseEntity<Member> getMember(@PathVariable Long memberId) {
        Member member = memberService.getMemberById(memberId);
        return ResponseEntity.ok(member);
    }

    @Operation(summary = "회원정보수정", description = "한명의 회원을 조회한다음 수정한다")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(존재하지않은회원)")
    @PatchMapping("/{memberId}")
    public ResponseEntity<Void> updateMember(
            @PathVariable Long memberId,
            @RequestBody @Valid MemberUpdateRequest request) {

        memberService.updateMember(memberId, request);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "회원정보삭제", description = "회원정보삭제")
    @ApiResponse(responseCode = "400" , description = "잘못된 요청(존재하지않은회원)")
    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long memberId) {
        memberService.deleteMember(memberId);
        return ResponseEntity.noContent().build();//
    }

}
