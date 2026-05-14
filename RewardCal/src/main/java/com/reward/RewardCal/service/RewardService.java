package com.reward.RewardCal.service;

import com.reward.RewardCal.dto.RewardResponse;
import com.reward.RewardCal.entity.Transaction;
import com.reward.RewardCal.exception.ResourceNotFoundException;
import com.reward.RewardCal.reporitory.TransactionRepository;
import com.reward.RewardCal.util.RewardUtil;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RewardService {

    @Autowired
    private TransactionRepository repository;

    public RewardResponse calculateRewards(Long customerId) {

        List<Transaction> transactions =
                repository.findByCustomerId(customerId);

        if (transactions.isEmpty()) {
            throw new ResourceNotFoundException("No transactions found");
        }

        Map<String, Integer> monthlyPoints = new HashMap<>();
        int total = 0;

        for (Transaction t : transactions) {
            int points = RewardUtil.calculatePoints(t.getAmount());
            String month = t.getTransactionDate().getMonth().toString();

            monthlyPoints.put(month,
                    monthlyPoints.getOrDefault(month, 0) + points);

            total += points;
        }

        RewardResponse response = new RewardResponse();
        response.setCustomerId(customerId);
        response.setMonthlyPoints(monthlyPoints);
        response.setTotalPoints(total);

        return response;
    }

    public @Nullable List<Transaction> getAllTransaction() {
        return repository.findAll();
    }
}