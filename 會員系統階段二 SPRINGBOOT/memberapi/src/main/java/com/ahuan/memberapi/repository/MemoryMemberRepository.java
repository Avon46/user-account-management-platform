package com.ahuan.memberapi.repository;
import com.ahuan.memberapi.model.Member;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;
@Repository
public class MemoryMemberRepository implements MemberRepository {
    private final Map<String ,Member> store = new HashMap<>();
    private Long sequence = 1L;
    @Override
    public Member save(Member member){
        store.put(normalizeEmail(member.getEmail()),member);
        return member;
    }
    @Override
    public Optional<Member> findByEmail(String email) {
        return Optional.ofNullable(store.get(normalizeEmail(email)));
    }
    @Override
    public Long nextId(){
        Long current = sequence;
        sequence++;
        return current;
    }
    private String normalizeEmail(String email){
        if(email == null){
            return "";
        }
        return email.trim().toLowerCase();
    }
    @Override
    public List<Member> findAll(){
        return new ArrayList<>(store.values());
    }

}
