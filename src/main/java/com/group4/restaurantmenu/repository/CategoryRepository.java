// Name: Awa Jabang
// Matric No: 22616043
// Role: Repositories
package com.group4.restaurantmenu.repository;

import com.group4.restaurantmenu.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByName(String name);

    boolean existsByNameIgnoreCase(String name);
}