package io.github.guseoh.board.article.api;

import io.github.guseoh.board.article.application.ArticleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/articles")
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping
    public ResponseEntity<ArticleResponse> create(
            @Valid @RequestBody ArticleCreateRequest request
    ) {
        ArticleResponse article =
                ArticleResponse.from(articleService.create(request.title(), request.content()));

        URI location = URI.create("/api/v1/articles/" + article.id());

        return ResponseEntity.created(location).body(article);
    }


    @GetMapping("/{id}")
    public ArticleResponse getById(@PathVariable("id") long id) {
        return articleService.findById(id)
                .map(ArticleResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
