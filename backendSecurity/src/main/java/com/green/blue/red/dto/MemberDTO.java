package com.green.blue.red.dto;

import com.green.blue.red.domain.MemberRole;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.web.HateoasPageableHandlerMethodArgumentResolver;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import javax.print.DocFlavor;
import java.util.*;


//@Builder
@Getter
@ToString
public class MemberDTO  extends User {
    private String email;
    private String pw;
    private String nickname;
    private boolean social;
    private List<String> roleNames=new ArrayList<>();

    //인증(authentication), 비밀번호 인증, 권한(Authority), 관리자, admin   인가
    public MemberDTO(String  email, String pw, String nickname, boolean social,List<String> roleNames){
        super(email,pw, roleNames.stream().map(i->new SimpleGrantedAuthority("ROLE_"+i)).toList());
        this.email= email;
        this.nickname = nickname;
        this.pw=pw;
        this.social=social;
        this.roleNames=roleNames;
    }
    public Map<String, Object> getClaims(){
        Map<String,Object> dataMap =new HashMap<>();
        dataMap.put("email",email);
        dataMap.put("pw",pw);
        dataMap.put("nickname",nickname);
        dataMap.put("social",social);
        dataMap.put("roleNames",roleNames);
        return dataMap;
    }
}
