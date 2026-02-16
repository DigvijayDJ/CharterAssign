package com.Assignment.rewardSystem.model;

import java.util.List;

public class CustomerRewardResponse {

    private String customerId;
    private List<MonthlyReward> monthlyRewards;
    private int totalPoints;

    public CustomerRewardResponse(String customerId,
                                  List<MonthlyReward> monthlyRewards,
                                  int totalPoints) {
        this.customerId = customerId;
        this.monthlyRewards = monthlyRewards;
        this.totalPoints = totalPoints;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<MonthlyReward> getMonthlyRewards() {
        return monthlyRewards;
    }

    public int getTotalPoints() {
        return totalPoints;
    }
}
