package org.youssef.customerservice;

import org.youssef.customerservice.config.CustomerConfigParams;
import org.youssef.customerservice.entities.Customer;
import org.youssef.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
        return args -> {
            customerRepository.save(Customer.builder()
                            .name("Anas")
                            .email("anas@gmail.com")
                    .build());

            customerRepository.save(Customer.builder()
                            .name("Anas2")
                            .email("anas2@gmail.com")
                    .build());

            customerRepository.save(Customer.builder()
                            .name("Anas3")
                            .email("anas3@gmail.com")
                    .build());

            customerRepository.findAll().forEach(c->{
                System.out.println("===========================");
                System.out.println(c.getId());
                System.out.println(c.getName());
                System.out.println(c.getEmail());
                System.out.println("===========================");
            });
        };
    }

}
