package com.example.serversidesimple1.Service;

import com.example.serversidesimple1.Entites.Company;
import com.example.serversidesimple1.Entites.Coupon;
import com.example.serversidesimple1.Entites.Credentional;
import com.example.serversidesimple1.Entites.Customer;
import com.example.serversidesimple1.Repositories.CompanyRepository;
import com.example.serversidesimple1.Repositories.CouponRepository;
import com.example.serversidesimple1.Repositories.CustomerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService extends ClientService {
    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository,
                           CompanyRepository companyRepository,
                           CouponRepository couponRepository){
        super(customerRepository, companyRepository, couponRepository);
        this.customerRepository=customerRepository;
    }
    @Override
    public boolean login(Credentional credentional) {
        Optional<Customer> customerOpt = customerRepository.findByEmailAndPassword(
                credentional.getEmail(), credentional.getPassword());
        return customerOpt.isPresent();
    }

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }
    public Optional<Customer> getCustomerById(int id){
        return  customerRepository.findById(id);
    }
    public Customer addCustomer(Customer customer){
        return customerRepository.save(customer);
    }
    public Customer updateCustomer(Customer customer){
        if (!customerRepository.existsById(customer.getId())) {
            throw new RuntimeException("customer not found");
        }
        return  customerRepository.save(customer);
    }
    public boolean deleteCustomer(int id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }
    public void purchaseCoupon(int customerId, int couponId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow();
        Coupon coupon = couponRepository.findById(couponId).orElseThrow();

        // בדיקות הלוגיקה:
        if (customer.getCoupons().contains(coupon)) {
            throw new IllegalArgumentException("Coupon already purchased");
        }
        if (coupon.getAmount() <= 0) {
            throw new IllegalArgumentException("Coupon out of stock");
        }
        LocalDate today = LocalDate.now();
        if (coupon.getExpiryDate().isBefore(today)) {
            throw new IllegalArgumentException("Coupon not valid at this date");
        }

        // הורדת הכמות מהרפוזיטורי והוספת הקופון ללקוח
        coupon.setAmount(coupon.getAmount() - 1);
        couponRepository.save(coupon);

        customer.getCoupons().add(coupon);
        customerRepository.save(customer);
    }
}
