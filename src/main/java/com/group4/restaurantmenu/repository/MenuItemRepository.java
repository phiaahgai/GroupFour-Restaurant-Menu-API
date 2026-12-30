package com.group4.restaurantmenu.repository;

import com.group4.restaurantmenu.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
}
