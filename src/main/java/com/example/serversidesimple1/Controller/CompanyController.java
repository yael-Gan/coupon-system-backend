package com.example.serversidesimple1.Controller;

import com.example.serversidesimple1.Entites.Company;
import com.example.serversidesimple1.Service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {
    private CompanyService companyService;

    @Autowired
    public CompanyController(CompanyService companyService){
        this.companyService=companyService;
    }
    @GetMapping
    public List<Company> getAllCompanies(){
        return  companyService.getAllCompanies();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable int id){
        Optional<Company>company=companyService.getCompanyById(id);
        return  company.map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }
    @PostMapping
    public Company addCompany(@RequestBody Company company){
        return  companyService.addCompany(company);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Company>updateCompany(@PathVariable int id,@RequestBody Company company){
        try {
            company.setId(id);
            Company updated = companyService.updateCompany(company);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable int id) {
        boolean deleted = companyService.deleteCompany(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
