package com.rido.ridoshop.service;

import com.rido.ridoshop.domain.item.Book;
import com.rido.ridoshop.domain.item.Item;
import com.rido.ridoshop.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    @Transactional
    public void saveItem(Item item) {
        itemRepository.save(item);
    }

    public List<Item> findItems() {
        return itemRepository.findAll();
    }

    public Item findOne(Long itemID) {
        Item findItem = itemRepository.findById(itemID)
                .orElseThrow(() -> new IllegalStateException("아이템을 찾을 수 없습니다."));

        return findItem;
    }

}
