package data;
import java.util.List;
public interface MemberRepository {
    Member save(Member member);
    Member findByEmail(String email);
    Long nextId();
    List<Member> findAll();
}
