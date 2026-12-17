package io.github.guseoh.board.member.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    @Query("select m.id from Member m where m.email = :email")
    Optional<Long> findIdByEmail(@Param("email") String email);

    boolean existsByEmail(@Param("email") String email);
}
