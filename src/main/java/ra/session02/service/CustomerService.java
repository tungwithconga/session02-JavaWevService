package ra.session02.service;

import ra.session02.model.entity.Customer;
import java.util.Optional;
import java.util.List;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    Optional<Customer> updateCustomer(Long id, Customer customer);
    Optional<Customer> getCustomerById(Long id);
    List<Customer> getAllCustomers();
}
