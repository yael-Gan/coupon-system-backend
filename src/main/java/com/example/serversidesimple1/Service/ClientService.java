package com.example.serversidesimple1.Service;

import com.example.serversidesimple1.Entites.Credentional;
import com.example.serversidesimple1.Entites.Customer;
import com.example.serversidesimple1.Repositories.CompanyRepository;
import com.example.serversidesimple1.Repositories.CouponRepository;
import com.example.serversidesimple1.Repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
@Service
public abstract class ClientService{
    protected CustomerRepository customerRepository;
    protected CompanyRepository companyRepository;
    protected CouponRepository couponRepository;

    public ClientService(CustomerRepository customerRepository, CompanyRepository companyRepository, CouponRepository couponRepository) {
        this.customerRepository = customerRepository;
        this.companyRepository=companyRepository;
        this.couponRepository=couponRepository;
    }

    public List<Customer> getCustomersSort(){
        List<Customer> customers = customerRepository.findAll();
        customers.sort(Comparator.comparing(Customer::getName));
        return customers;
    }

   public Customer getCustomersById(int id)
   {
      return customerRepository.findById(id).orElseThrow(()->new RuntimeException
       ("Customer not found with id: " + id));
   }


   public  Customer addCustomer(Customer customer){
        return customerRepository.save(customer);
   }

   public Customer updateCustomer(Customer customer){
        Customer c=customerRepository.findById(customer.getId())
                .orElseThrow(()->new RuntimeException("Customer not found with id: " + customer.getId()));
        c.setName(customer.getName());
        c.setAge(customer.getAge());
        c.set_coupons(customer.getCoupons());
        return customerRepository.save(c);
   }

   public void deleteCustomerById(int id){
        customerRepository.deleteById(id);
   }
   public abstract boolean login(Credentional credentional);
}
