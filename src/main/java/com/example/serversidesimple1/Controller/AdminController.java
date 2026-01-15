package com.example.serversidesimple1.Controller;

import com.example.serversidesimple1.Entites.Company;
import com.example.serversidesimple1.Entites.Customer;
import com.example.serversidesimple1.Service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService adminService;
    public AdminController(AdminService adminService){
        this.adminService=adminService;
    }
    //Companies
    @GetMapping("/companies")
    public List<Company>getAllCompanies(){
        return adminService.getAllCompanies();
    }
    @GetMapping("/companies/{id}")
    public ResponseEntity<Company>getCompanyById(@PathVariable int id){
        return adminService.getCompanyById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/companies/{id}")
    public ResponseEntity<Company> updateCompany(@PathVariable int id, @RequestBody Company company) {
        company.setId(id);
        return ResponseEntity.ok(adminService.updateCompany(company));
    }
    @DeleteMapping("/companies/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable int id) {
        boolean deleted = adminService.deleteCompany(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
//////Customers /////
@GetMapping("/customers")
public List<Customer> getAllCustomers() {
    return adminService.getAllCustomers();
}
    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable int id) {
        return adminService.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/customers")
    public Customer addCustomer(@RequestBody Customer customer) {
        return adminService.addCustomer(customer);
    }
    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable int id, @RequestBody Customer customer) {
        customer.setId(id);
        return ResponseEntity.ok(adminService.updateCustomer(customer));
    }
    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable int id) {
        boolean deleted = adminService.deleteCustomer(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

}
