package com.ironlady.wardrobe.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.ironlady.wardrobe.entity.WardrobeItem;
import com.ironlady.wardrobe.repository.WardrobeRepository;

@Service
public class WardrobeService {

    private final WardrobeRepository repo;

    public WardrobeService(WardrobeRepository repo) {
        this.repo = repo;
    }

    public List<WardrobeItem> getAllItems() {
        return repo.findAll();
    }

    public void saveItem(WardrobeItem item) {
        repo.save(item);
    }

    public WardrobeItem getItem(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteItem(Long id) {
        repo.deleteById(id);
    }
}
