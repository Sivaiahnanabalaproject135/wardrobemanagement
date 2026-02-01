package com.ironlady.wardrobe.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ironlady.wardrobe.entity.WardrobeItem;

public interface WardrobeRepository extends JpaRepository<WardrobeItem, Long> {
}
