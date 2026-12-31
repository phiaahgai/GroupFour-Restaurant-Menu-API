// Name: Awa Jabang
// Matric No: 22616043
// Role: Repositories
package com.group4.restaurantmenu.repository;

import com.group4.restaurantmenu.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByCategoryId(Long categoryId);
}