package io.github.guseoh.board.article.domain;

/**
 * 목록 쿼리 한 행을 담는 조회용 DTO
 * @param id
 * @param title
 */
public record ArticleSummary (
        Long id, String title
){
}
