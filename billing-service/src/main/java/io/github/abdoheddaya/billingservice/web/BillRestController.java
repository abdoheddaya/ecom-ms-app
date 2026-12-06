package io.github.abdoheddaya.billingservice.web;

import io.github.abdoheddaya.billingservice.entities.Bill;
import io.github.abdoheddaya.billingservice.feign.CustomerServiceRestClient;
import io.github.abdoheddaya.billingservice.feign.InventoryServiceRestClient;
import io.github.abdoheddaya.billingservice.model.Customer;
import io.github.abdoheddaya.billingservice.repository.BillRepository;
import io.github.abdoheddaya.billingservice.repository.ProductItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BillRestController {
    @Autowired
    private BillRepository billRepository;
    @Autowired
    private ProductItemRepository productItemRepository;
    @Autowired
    private CustomerServiceRestClient customerServiceRestClient;
    @Autowired
    private InventoryServiceRestClient inventoryServiceRestClient;

    @GetMapping("/bills/{id}")
    public Bill getBillById(@PathVariable Long id) {
        Bill bill = billRepository.findById(id).get();
        Customer customer = customerServiceRestClient.findCustomerById(bill.getCustomerId());
        bill.setCustomer(customer);
        bill.getProductItems().forEach(pi -> {
            pi.setProduct(
                    inventoryServiceRestClient.getProduct(pi.getProductId()));
        });
        return bill;
    }

}
