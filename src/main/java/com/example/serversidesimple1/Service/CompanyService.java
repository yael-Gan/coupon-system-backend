package com.example.serversidesimple1.Service;

import com.example.serversidesimple1.Entites.Company;
import com.example.serversidesimple1.Entites.Credentional;
import com.example.serversidesimple1.Repositories.CompanyRepository;
import com.example.serversidesimple1.Repositories.CouponRepository;
import com.example.serversidesimple1.Repositories.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService extends ClientService {
    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository,
                          CustomerRepository customerRepository,
                          CouponRepository couponRepository) {
        super(customerRepository, companyRepository, couponRepository);
        this.companyRepository = companyRepository;
    }
    @Override
    public boolean login(Credentional credentional) {
        Optional<Company> companyOpt = companyRepository.findByEmailAndPassword(
                credentional.getEmail(), credentional.getPassword());
        return companyOpt.isPresent();
    }
    public List<Company> getAllCompanies(){
        return companyRepository.findAll();
    }
    public Optional<Company> getCompanyById(int id){
        return companyRepository.findById(id);
    }
    public Company addCompany(Company company){
        return companyRepository.save(company);
    }
    public Company updateCompany(Company company){
        Company existing= companyRepository.findById(company.getId()).orElseThrow(()->new RuntimeException("company not found"));
        return  companyRepository.save(company);
    }

    public boolean deleteCompany(int id) {
        if (companyRepository.existsById(id)) {
            companyRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
