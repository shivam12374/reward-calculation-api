package com.reward.RewardCal.controller;

import com.reward.RewardCal.dto.RewardResponse;
import com.reward.RewardCal.entity.Transaction;
import com.reward.RewardCal.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    @Autowired
    private RewardService rewardService;

    @GetMapping("/getAllTransaction")
    public ResponseEntity<List<Transaction>> getAllTransaction(){
        return ResponseEntity.ok(
                rewardService.getAllTransaction()
        );
    }


    @GetMapping("/{customerId}")
    public ResponseEntity<RewardResponse> getRewards(
            @PathVariable Long customerId) {

        RewardResponse rewardResponse = rewardService.calculateRewards(customerId);
        return ResponseEntity.ok(
                rewardResponse
        );
    }
}


