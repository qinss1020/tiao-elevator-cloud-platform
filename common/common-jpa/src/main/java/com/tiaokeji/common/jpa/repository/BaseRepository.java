package com.tiaokeji.common.jpa.repository;

import com.tiaokeji.common.jpa.domain.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

@NoRepositoryBean
public interface BaseRepository<T extends BaseEntity, ID>
        extends JpaRepository<T, ID>, 
                PagingAndSortingRepository<T, ID>, 
                JpaSpecificationExecutor<T> {

    // 默认提供逻辑删除操作
    default void softDelete(T entity) {
        entity.setDeleted(true);
        save(entity);
    }
}
