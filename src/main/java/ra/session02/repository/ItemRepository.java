package ra.session02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session02.model.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
