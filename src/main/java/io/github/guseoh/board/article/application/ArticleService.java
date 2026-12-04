package io.github.guseoh.board.article.application;

import io.github.guseoh.board.article.domain.Article;
import io.github.guseoh.board.article.domain.ArticleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @Transactional
    public Article create(String title, String content) {
        return articleRepository.save(new Article(title, content));
    }

    @Transactional(readOnly = true)
    public Optional<Article> findById(long id) {
        return articleRepository.findById(id);
    }
}
