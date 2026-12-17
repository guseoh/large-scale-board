package io.github.guseoh.board.article.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "articles")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    //@Lob    // JPA에서 데이터베이스의 대용량 데이터를 저장하는 컬럼과 매핑할 때 사용 ex: 긴 글, 이미지, 파일 등
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String content;

    public Article(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // Java 객체의 상태 변경
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
