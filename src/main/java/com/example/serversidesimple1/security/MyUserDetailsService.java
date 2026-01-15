package com.example.serversidesimple1.security;

import com.example.serversidesimple1.Entites.Company;
import com.example.serversidesimple1.Repositories.CompanyRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final CompanyRepository companyRepository;

    public MyUserDetailsService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Company company = companyRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(company.getCredentional().getEmail())
                .password(company.getCredentional().getPassword())
                .roles("COMPANY")
                .build();
    }
}
