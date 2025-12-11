package com.example.prcatice.controller;

import com.example.prcatice.model.Customer;
import com.example.prcatice.model.InvestmentRow;
import com.example.prcatice.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("customers", service.getAll());
        return "records";
    }

    @GetMapping("/add")
    public String showAddPage(){
        return "addfrom";
    }

    @PostMapping("/add")
    public String addCustomer(Customer customer, Model model){
        if (service.exists(customer.getCustomerNumber())){
//            model.addAttribute("error","The record you are trying to add is already existing. Choose a different customer number");
            return "redirect:/?error=1";
        }
        service.save(customer);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditPage(@PathVariable int id, Model model){ //@PathVariable 从url提取id
        Customer customer = service.getById(id);

        if (customer==null){
            return "redirect:/";
        }
        model.addAttribute("customer", customer);//创送旧资料给页面
        return "editrecord";
    }

    @PostMapping("/edit")
    public String updateCustomer(Customer customer){
        service.save(customer);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable int id){
        service.delete(id);
        return "redirect:/";
    }

    @GetMapping("/project/{id}")
    public String showProjected(@PathVariable int id, Model model){
        Customer customer = service.getById(id);

        if (customer==null){
            return "redirect:/";
        }

        double rate = customer.getSavingType().equals("Saving-Deluxe")?0.15:0.10;

        List<InvestmentRow> rows = calculateInvestment(customer.getDeposit(), rate, customer.getYears());

        model.addAttribute("customer", customer);
        model.addAttribute("rows", rows);

        return "investment";
    }

    private List<InvestmentRow> calculateInvestment(double deposit, double rate, int years) {

        List<InvestmentRow> list = new ArrayList<>();

        double starting = deposit;

        for (int year = 1; year <= years; year++) {
            double interest = starting * rate;
            double ending = starting + interest;

            list.add(new InvestmentRow(year, starting, interest, ending));

            starting = ending;  // 下一年的起始金额
        }

        return list;
    }



}
