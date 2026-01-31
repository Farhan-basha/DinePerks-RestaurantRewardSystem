package com.dineperks.service;

import com.dineperks.model.MenuItem;
import com.dineperks.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenuService {

    private final MenuItemRepository menuRepo;

    public MenuService(MenuItemRepository menuRepo) {
        this.menuRepo = menuRepo;
    }

    public List<MenuItem> getAll() {
        return menuRepo.findAll();
    }

    public MenuItem create(MenuItem item) {
        return menuRepo.save(item);
    }

    public Optional<MenuItem> findById(String id) {
        return menuRepo.findById(id);
    }

    public void delete(String id) {
        menuRepo.deleteById(id);
    }

    // ✅ FIXED UPDATE METHOD
    public MenuItem update(String id, MenuItem item) {

        MenuItem existing = menuRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Menu item not found with id: " + id));

        // 🔁 Update fields (adjust according to your MenuItem model)
        existing.setName(item.getName());
        existing.setDescription(item.getDescription());
        existing.setPrice(item.getPrice());
        existing.setCategory(item.getCategory());
        existing.setImageUrl(item.getImageUrl());

        return menuRepo.save(existing);
    }
}
