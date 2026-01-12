package com.benchmark.servicec.repositories;

import com.benchmark.servicec.entities.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {
    Page<Item> findByCategory_Id(Long categoryId, Pageable pageable);

    @Query("select i from Item i join fetch i.category where i.category.id = :categoryId")
    List<Item> findByCategoryIdWithCategory(@Param("categoryId") Long categoryId);
}
