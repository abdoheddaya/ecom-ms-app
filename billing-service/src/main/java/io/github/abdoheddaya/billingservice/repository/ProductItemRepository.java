package io.github.abdoheddaya.billingservice.repository;

import io.github.abdoheddaya.billingservice.entities.Bill;
import io.github.abdoheddaya.billingservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource
public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
    List<ProductItem> findByBillId(Long billId);
}
