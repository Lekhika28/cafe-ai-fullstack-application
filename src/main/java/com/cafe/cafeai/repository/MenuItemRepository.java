package com.cafe.cafeai.repository;

import com.cafe.cafeai.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    List<MenuItem> findByCategory(String category);
    List<MenuItem> findByIsAvailableTrue();
    List<MenuItem> findByIsAiGeneratedTrue();

    @Query("SELECT m FROM MenuItem m WHERE " +
            "LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(m.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<MenuItem> searchItems(@Param("keyword") String keyword);

    List<MenuItem> findByPopularityGreaterThanEqual(int popularity);
}