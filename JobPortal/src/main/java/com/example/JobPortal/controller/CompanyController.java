package com.example.JobPortal.controller;

import com.example.JobPortal.entity.Company;
import com.example.JobPortal.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired private CompanyService companyService;

    @GetMapping
    public List<Company> getAllCompanies() { return companyService.getAllCompanies(); }

    @GetMapping("/{id}")
    public Company getCompanyById(@PathVariable int id) { return companyService.getCompanyId(id); }

    @PostMapping
    public Company saveCompany(@RequestBody Company company) { return companyService.saveCompany(company); }

    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable int id) { companyService.deleteCompany(id); }
}
