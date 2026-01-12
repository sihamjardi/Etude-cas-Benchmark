package com.benchmark.servicec.controllers;

import com.benchmark.servicec.entities.Item;
import com.benchmark.servicec.services.ItemService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public Page<Item> getAll(@RequestParam int page, @RequestParam int size,
                             @RequestParam(required = false) Long categoryId) {
        if (categoryId != null) {
            return itemService.getItemsByCategory(categoryId, PageRequest.of(page, size));
        }
        return itemService.getAllItems(PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public Item getById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }

    @PostMapping
    public Item create(@RequestBody Item item) {
        return itemService.createItem(item);
    }

    @PutMapping("/{id}")
    public Item update(@PathVariable Long id, @RequestBody Item item) {
        return itemService.updateItem(id, item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        itemService.deleteItem(id);
    }
}
