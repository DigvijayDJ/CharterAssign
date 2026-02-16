package com.Assignment.rewardSystem.service;

import java.util.List;

import com.Assignment.rewardSystem.model.CustomerRewardResponse;

public interface RewardService {
    List<CustomerRewardResponse> calculateRewards();
}
