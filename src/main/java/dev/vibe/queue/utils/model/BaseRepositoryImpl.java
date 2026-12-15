package dev.vibe.queue.utils.model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class BaseRepositoryImpl<T, ID> extends SimpleJpaRepository<T, ID> implements BaseRepository<T, ID> {

    private final EntityManager em;

    public BaseRepositoryImpl(JpaEntityInformation<T, ?> entityInformation, EntityManager entityManager) {
        super(entityInformation, entityManager);
        this.em = entityManager;
    }

    @Override
    public <R> PageResult<R> search(Function<CriteriaBuilder, CriteriaQuery<R>> queryFunc, Function<CriteriaBuilder, CriteriaQuery<Long>> countFunc, int page, int size) {
        var items = em.createQuery(queryFunc.apply(em.getCriteriaBuilder()))
                .setFirstResult((page - 1) * size)
                .setMaxResults(size)
                .getResultList();

        var count = em.createQuery(countFunc.apply(em.getCriteriaBuilder())).getSingleResult();

        return new PageResult<>(items, count, page, size);
    }

    @Override
    public <R> List<R> search(Function<CriteriaBuilder, CriteriaQuery<R>> queryFunc) {
        return em.createQuery(queryFunc.apply(em.getCriteriaBuilder())).getResultList();
    }

    @Override
    public <R> Optional<R> searchOne(Function<CriteriaBuilder, CriteriaQuery<R>> queryFunc) {
        return Optional.ofNullable(
                em.createQuery(queryFunc.apply(em.getCriteriaBuilder())).getSingleResult()
        );
    }

    @Override
    public long count(Function<CriteriaBuilder, CriteriaQuery<Long>> countFunc) {
        return em.createQuery(countFunc.apply(em.getCriteriaBuilder())).getSingleResult();
    }

    @Override
    public <R> List<R> search(Function<CriteriaBuilder, CriteriaQuery<R>> queryFunc, int limit) {
        return em.createQuery(queryFunc.apply(em.getCriteriaBuilder()))
                .setMaxResults(limit)
                .setFirstResult(0).getResultList();
    }
}
