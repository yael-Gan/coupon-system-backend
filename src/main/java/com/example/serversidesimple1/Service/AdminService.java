package com.example.serversidesimple1.Service;

import com.example.serversidesimple1.Entites.Company;
import com.example.serversidesimple1.Entites.Credentional;
import com.example.serversidesimple1.Entites.Customer;
import com.example.serversidesimple1.Repositories.CompanyRepository;
import com.example.serversidesimple1.Repositories.CouponRepository;
import com.example.serversidesimple1.Repositories.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService extends ClientService {
private final CompanyService companyService;
private final CustomerService customerService;
public AdminService(CompanyService companyService, CustomerService customerService, CustomerRepository customerRepository, CompanyRepository companyRepository, CouponRepository couponRepository){
    super(customerRepository, companyRepository, couponRepository);
    this.companyService=companyService;
    this.customerService=customerService;
}
@Override
public boolean login(Credentional credentional){
    return "admin@admin.com".equals(credentional.getEmail())&& "admin".equals(credentional.getPassword());
}
//Companies
    public List<Company> getAllCompanies(){
     return companyService.getAllCompanies();
}
    public Optional<Company> getCompanyById(int id) {
        return companyService.getCompanyById(id);
    }
    public Company addCompany(Company company) {
        return companyService.addCompany(company);
    }
    public Company updateCompany(Company company){
    return companyService.updateCompany(company);
    }
    public boolean deleteCompany(int id){
    return companyService.deleteCompany(id);
    }
    //Customers
    public List<Customer>getAllCustomers(){
    return customerService.getAllCustomers();
    }
    public Optional<Customer>getCustomerById(int id){
    return customerService.getCustomerById(id);
    }
    public Customer addCustomer(Customer customer){
    return customerService.addCustomer(customer);
    }
    public Customer updateCustomer(Customer customer){
    return customerService.updateCustomer(customer);
    }
    public boolean deleteCustomer(int id){
    return  customerService.deleteCustomer(id);
    }
}
