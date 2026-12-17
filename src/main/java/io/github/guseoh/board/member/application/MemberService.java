package io.github.guseoh.board.member.application;

import com.sun.jdi.request.DuplicateRequestException;
import io.github.guseoh.board.member.domain.Member;
import io.github.guseoh.board.member.domain.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

//todo: 개선 필요
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    public Member signup(String email, String rawPassword) {

        if (memberRepository.existsByEmail(email)) {
            throw new DuplicateRequestException();
        }

        String passwordHash = passwordEncoder.encode(rawPassword);

        return memberRepository.save(new Member(email, passwordHash));
    }

    public Optional<Long> findIdByEmail(String email) {
        return memberRepository.findIdByEmail(email);
    }

}
