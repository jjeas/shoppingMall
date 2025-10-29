package com.green.blue.red.service;

import com.green.blue.red.domain.Member;
import com.green.blue.red.domain.MemberRole;
import com.green.blue.red.dto.MemberDTO;
import com.green.blue.red.dto.MemberModifyDTO;
import com.green.blue.red.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.*;
import org.springframework.http.server.reactive.HttpHeadResponseDecorator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.beans.Encoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final ModelMapper mapper;
    private final PasswordEncoder encoder;

    @Override
    public MemberDTO getKakaoMember(String accessToken) {
        String email = getEmailFromKakaoAccessToken(accessToken);
        log.info("getKakaoMember service => email: {}", email);
        Optional<Member> result = memberRepository.findById(email);
        //기존의 회원
        if(result.isPresent()) return entityToDTO(result.get());

        //회원이 아니였다면 닉네임은 "소셜회원"으로 패스워드는 임의로 생성
        Member socialMember = makeSocialMember(email);
        memberRepository.save(socialMember);
        return entityToDTO(socialMember);
    }

    @Override
    public void modifyMember(MemberModifyDTO memberModifyDTO) {
        Optional<Member> result = memberRepository.findById(memberModifyDTO.getEmail());
        Member member = result.orElseThrow();
        member.changePw(encoder.encode(memberModifyDTO.getPw()));
        member.changeSocial(false);
        member.changeNickname(memberModifyDTO.getNickname());
        memberRepository.save(member);
    }

    private String makeTempPassword() {
        StringBuffer buffer = new StringBuffer();
        for(int i = 0;  i < 10; i++){
            buffer.append(  (char) ( (int)(Math.random()*55) + 65  ));
        }
        return buffer.toString();
    }

    private Member makeSocialMember(String email) {
        String tempPassword = makeTempPassword();
        log.info("tempPassword: " + tempPassword);
        String nickname = "소셜회원";
        Member member = Member.builder()
                .email(email)
                .pw(encoder.encode(tempPassword))
                .nickname(nickname)
                .social(true)
                .build();
        member.addRole(MemberRole.USER);
        return member;
    }


    private String getEmailFromKakaoAccessToken(String accessToken) {
        final String kakaoMeUrl = "https://kapi.kakao.com/v2/user/me";
        if (accessToken == null || accessToken.isBlank()) {
            throw new IllegalArgumentException("Access Token is null/blank");
        }

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);                 // Authorization: Bearer ...
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response =
                restTemplate.exchange(kakaoMeUrl, HttpMethod.GET, entity, Map.class);

        log.info("res: {}", response);

        Map<String, Object> body = response.getBody();
        if (body == null) {
            throw new IllegalStateException("Empty body from Kakao");
        }

        // ✅ 스네이크 케이스
        Object accObj = body.get("kakao_account");
        if (!(accObj instanceof Map)) {
            log.warn("kakao_account is missing. body={}", body);
            return null; // 혹은 throw new IllegalStateException(...)
        }

        Map<String, Object> kakaoAccount = (Map<String, Object>) accObj;

        String email = (String) kakaoAccount.get("email"); // null 가능
        Boolean hasEmail = (Boolean) kakaoAccount.get("has_email");
        Boolean needsAgree = (Boolean) kakaoAccount.get("email_needs_agreement");

        log.info("email={}, hasEmail={}, needsAgreement={}", email, hasEmail, needsAgree);

        return email;  // String 반환
    }
}

