package io.github.guseoh.board.article.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    /*
        메서드 이름: findAll: 전체 데이터를 조회 + Projected: "엔티티 전체가 아니라 일부만 뽑아서(투영해서) 가져오겠다"
        Pageable: : "몇 번째 페이지(page), 한 페이지에 몇 개(size), 어떤 기준으로 정렬(sort)"할지 담아 넘기는 객체
        Page<...>
        - 잘라온 데이터 목록뿐만 아니라, "전체 글이 몇 개인지", "다음 페이지가 있는지" 같은 페이징 정보까지 포함
        - 이를 위해 내부적으로 전체 개수를 세는 COUNT 쿼리도 같이 실행
     */
    Page<ArticleSummary> findAllProjectedBy(Pageable pageable);
}
