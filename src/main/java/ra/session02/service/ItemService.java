package ra.session02.service;

import ra.session02.model.entity.Item;
import java.util.List;
import java.util.Optional;

public interface ItemService {
    Item createItem(Item item);
    Optional<Item> updateItem(Long id, Item item);
    Optional<Item> getItemById(Long id);
    List<Item> getAllItems();
    boolean deleteItem(Long id);
}
