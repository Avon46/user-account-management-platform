package com.ahuan.memberapi.repository;
import java.util.List;
import com.ahuan.memberapi.model.Member;
import java.util.Optional;
public interface MemberRepository {

    Member save(Member member);

    Optional<Member> findByEmail(String email);

    Long nextId();
    
    List<Member> findAll();


}
