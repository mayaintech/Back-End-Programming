package com.example.d288t1.bootstrap;


import com.example.d288t1.dao.CustomerRepository;
import com.example.d288t1.dao.DivisionRepository;
import com.example.d288t1.entities.Customer;
import com.example.d288t1.entities.Division;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class BootstrapData implements CommandLineRunner {

   private final CustomerRepository customerRepository;
   private final DivisionRepository divisionRepository;

   public BootstrapData(CustomerRepository customerRepository , DivisionRepository divisionRepository) {
       this.customerRepository = customerRepository;
       this.divisionRepository = divisionRepository;
   }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        if (customerRepository.count() <= 1) {

            Division division = divisionRepository.findById(52L).orElse(null);



                Customer jane = new Customer("Jane", "Dough", "456 Example St", "123456", "9999991234", division);
                Customer izuku = new Customer("Izuku", "Midori", "123 Japan Ave", "789456", "1111112345", division);
                Customer ocha = new Customer("Ocha", "Uraraka", "789 Manga Lane", "123789", "3333334567", division);
                Customer toshinori = new Customer("Toshinori", "Yagee", "333 Peace St", "101112", "8888889101", division);
                Customer rumi = new Customer("Rumi", "Mirko", "999 Hero Ave", "147852", "5555551234", division);


                division.getCustomers().add(jane);
                division.getCustomers().add(izuku);
                division.getCustomers().add(ocha);
                division.getCustomers().add(toshinori);
                division.getCustomers().add(rumi);



                customerRepository.save(jane);
                customerRepository.save(izuku);
                customerRepository.save(ocha);
                customerRepository.save(toshinori);
                customerRepository.save(rumi);




        }
    }
}
