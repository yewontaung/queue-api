package dev.vibe.queue.utils.model;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@NoRepositoryBean
public interface BaseRepository<T, ID> extends JpaRepository<T, ID> {

    <R> PageResult<R> search(
            Function<CriteriaBuilder, CriteriaQuery<R>> queryFunc,
            Function<CriteriaBuilder, CriteriaQuery<Long>> countFunc,
            int page, int size);

    <R> List<R> search(Function<CriteriaBuilder, CriteriaQuery<R>> queryFunc);

    <R> List<R> search(Function<CriteriaBuilder, CriteriaQuery<R>> queryFunc, int limit);

    <R> Optional<R> searchOne(Function<CriteriaBuilder, CriteriaQuery<R>> queryFunc);

    long count(Function<CriteriaBuilder, CriteriaQuery<Long>> countFunc);

}
