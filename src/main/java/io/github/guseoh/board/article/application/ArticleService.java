package io.github.guseoh.board.article.application;

import io.github.guseoh.board.article.domain.Article;
import io.github.guseoh.board.article.domain.ArticleRepository;
import io.github.guseoh.board.article.domain.ArticleSummary;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;

    @Transactional
    public Article create(String title, String content) {
        return articleRepository.save(new Article(title, content));
    }

    @Transactional(readOnly = true)
    public Optional<Article> findById(long id) {
        return articleRepository.findById(id);
    }

    /*
        .map(article -> { ... }): Optional이 제공하는 메서드로, 내부에 값이 존재할 때만 람다식 코드르 실행.

     */
    @Transactional
    public Optional<Article> update(long id, String title, String content) {
        return articleRepository.findById(id)
                .map(article -> {
                    article.update(title, content);
                    return article;
                });
    }

    @Transactional
    public boolean delete(long id) {
        Optional<Article> article = articleRepository.findById(id);

        if (article.isEmpty()) {
            return false;
        }
        articleRepository.delete(article.get());

        return true;
    }

    @Transactional(readOnly = true)
    public Page<ArticleSummary> findPage(int page, int size) {
        PageRequest pageRequest = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, "id")

        );

        return articleRepository.findAllProjectedBy(pageRequest);
    }
}
