package com.Assignment.rewardSystem.controller;



import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import com.Assignment.rewardSystem.model.CustomerRewardResponse;
import com.Assignment.rewardSystem.service.RewardService;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
@Tag(name = "Rewards", description = "Reward calculation APIs")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @GetMapping
    @Operation(summary = "Get reward points per customer per month")
    public List<CustomerRewardResponse> getRewards() {
        return rewardService.calculateRewards();
    }
}
