package com.reward.RewardCal.config;

import com.reward.RewardCal.entity.Transaction;
import com.reward.RewardCal.reporitory.TransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadData(TransactionRepository repository) {
        return args -> {

            repository.save(new Transaction(null, 1L, 120.0, LocalDate.now().minusMonths(1)));
            repository.save(new Transaction(null, 1L, 75.0, LocalDate.now().minusMonths(2)));
            repository.save(new Transaction(null, 2L, 200.0, LocalDate.now().minusMonths(1)));

        };
    }
}
