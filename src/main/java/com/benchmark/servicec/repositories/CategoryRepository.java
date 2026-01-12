package com.benchmark.servicec.repositories;

import com.benchmark.servicec.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}
