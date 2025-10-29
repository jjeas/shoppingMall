package com.green.blue.red.repository;

import com.green.blue.red.domain.Member;
import com.green.blue.red.domain.MemberRole;
import com.green.blue.red.dto.MemberDTO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.swing.plaf.basic.BasicBorders;
import java.util.*;

@SpringBootTest
@Slf4j
public class MemberRepositoryTests {
    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private PasswordEncoder encoder;


    @Test
    public void testInsertMember(){
            Member member = Member.builder()
                    .email("darkiss2355@gmail.com")
                    .pw(encoder.encode("1111"))
                    .nickname("전재석")
                    .build();
            member.addRole(MemberRole.USER);
            member.addRole(MemberRole.MANAGER);
            member.addRole(MemberRole.ADMIN);
            memberRepository.save(member);
        }
    }
//    private MemberDTO toDTO(Member member){
//        MemberDTO data = MemberDTO.builder()
//                .email(member.getEmail())
//                .memberRoleList(member.getMemberRoleList())
//                .nickname(member.getNickname())
//                .pw(member.getPw())
//                .social(member.isSocial())
//                .build();
//        log.info("111) dto: check:{}" ,data);
//        return data;
//    }
//    @Test
//    public void testRead(){
//        //문1)
//        // 반복문 활용하여 user1 , user9번까지 조회하고 MemberDTO를 만들어서 저장
//        List<MemberDTO> resultList=new ArrayList<>();
//        for (int i = 0; i <10 ; i++) {
//            MemberDTO member = toDTO(memberRepository.getWithRole("user"+i+"@aaa.com"));
//            log.info("{}" ,member);
//            resultList.add(member);
//        }
//        //문2)
//        //{"user":[] ,"manager:[] ,"admin":[]}        //대응되는 email 저장
//        Map<String,List<String>> map=new HashMap<>();
//        List<String> keys = Arrays.asList("admin", "manager", "user");
//        List<MemberRole> memberRoleList = Arrays.asList(MemberRole.ADMIN,MemberRole.MANAGER,MemberRole.USER);
//        Map<MemberRole,String> keyAndValueMapping= new HashMap<>();
//        for (int i = 0; i < keys.size(); i++) {
//            keyAndValueMapping.put(memberRoleList.get(i),keys.get(i));
//        }
//        for(String u: keys){
//            for (MemberDTO i : resultList) {
//                map.computeIfAbsent(u, k -> new ArrayList<>());
//                for (MemberRole role : i.getMemberRoleList()) {
//
//                    try {
//                        String value = keyAndValueMapping.get(role);
//                        log.info("check 222) key {}, value:{} ", role,value);
//
//                        map.get(value).add(i.getEmail());
//                    } catch (Exception e){
//                        e.printStackTrace();
//                    }
//
//                }
//            }
//        }
//        log.info("map:{}",map);
//
//    }
//
//
//    @Test
//    public void testRead22() {
//        // 1) user1 ~ user9 (user0 제외)
//        List<MemberDTO> resultList = new ArrayList<>();
//        for (int i = 1; i <= 9; i++) {
//            var entity = memberRepository.getWithRole("user" + i + "@aaa.com");
//            if (entity == null) continue; // 방어
//            MemberDTO member = toDTO(entity);
//            if (member == null) continue;
//            log.info("{}", member);
//            resultList.add(member);
//        }
//
//        // 2) 역할별 이메일 수집용 맵 초기화 (비어있어도 키 존재)
//        Map<String, List<String>> map = new HashMap<>();
//        map.put("admin",   new ArrayList<>());
//        map.put("manager", new ArrayList<>());
//        map.put("user",    new ArrayList<>());
//
//        // 역할 → 키 문자열 매핑
//        Map<MemberRole, String> roleKey = new EnumMap<>(MemberRole.class);
//        roleKey.put(MemberRole.ADMIN,   "admin");
//        roleKey.put(MemberRole.MANAGER, "manager");
//        roleKey.put(MemberRole.USER,    "user");
//
//        // 3) 단일 루프: 회원별 보유 역할을 돌며 바로 추가
//        for (MemberDTO m : resultList) {
//            if (m.getMemberRoleList() == null) continue;
//            for (MemberRole r : m.getMemberRoleList()) {
//                String k = roleKey.get(r);
//                if (k == null) continue; // 매핑 안 된 역할은 스킵
//                map.get(k).add(m.getEmail());
//            }
//        }
//
//        log.info("map: {}", map);
//    }

