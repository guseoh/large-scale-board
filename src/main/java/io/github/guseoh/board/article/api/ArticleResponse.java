package io.github.guseoh.board.article.api;

import io.github.guseoh.board.article.domain.Article;

public record ArticleResponse(
        Long id, String title, String content
) {
    public static ArticleResponse from(Article article) {
        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getContent()
        );
    }
}
