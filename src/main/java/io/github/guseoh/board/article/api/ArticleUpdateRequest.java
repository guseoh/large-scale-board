package io.github.guseoh.board.article.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ArticleUpdateRequest(
        @NotBlank @Size(max = 100) String title,
        @NotBlank String content
) {
}
