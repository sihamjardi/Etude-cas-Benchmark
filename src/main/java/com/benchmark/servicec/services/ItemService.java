package com.benchmark.servicec.services;

import com.benchmark.servicec.entities.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ItemService {
    Page<Item> getAllItems(Pageable pageable);
    Page<Item> getItemsByCategory(Long categoryId, Pageable pageable);
    Item getItemById(Long id);
    Item createItem(Item item);
    Item updateItem(Long id, Item item);
    void deleteItem(Long id);
}
