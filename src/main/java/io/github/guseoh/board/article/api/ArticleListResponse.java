package io.github.guseoh.board.article.api;

import io.github.guseoh.board.article.domain.ArticleSummary;
import org.springframework.data.domain.Page;

import java.util.List;

// 게시글 목록 전체와 페이지네이션 정보
public record ArticleListResponse(
        List<Item> items,   // 게시글 목록 데이터
        int page,
        int size,
        long totalElements,
        int totalPages
) {

    public static ArticleListResponse from(Page<ArticleSummary> result) {
        List<Item> items = result.getContent().stream()
                .map(article -> new Item(article.id(), article.title()))
                .toList();

        return new ArticleListResponse(
                items,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

    // 게시글 목록에서 게시글 하나를 표현하기 위한 DTO
    public record Item(Long id, String title) {
    }
}
