package com.Assignment.rewardSystem.service;

import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Assignment.rewardSystem.exception.InvalidTransactionException;
import com.Assignment.rewardSystem.model.CustomerRewardResponse;
import com.Assignment.rewardSystem.model.MonthlyReward;
import com.Assignment.rewardSystem.model.Transaction;

@Service
public class RewardServiceImpl implements RewardService{
    
    private List<Transaction> getTransactions() {
        return List.of(
                new Transaction("C1", 120, java.time.LocalDate.of(2026, 1, 10)),
                new Transaction("C1", 75, java.time.LocalDate.of(2026, 1, 15)),
                new Transaction("C1", 200, java.time.LocalDate.of(2026, 2, 5)),
                new Transaction("C2", 50, java.time.LocalDate.of(2026, 1, 5)),
                new Transaction("C2", 130, java.time.LocalDate.of(2026, 2, 7)),
                new Transaction("C2", 90, java.time.LocalDate.of(2026, 3, 12))
        );
    }

    @Override
    public List<CustomerRewardResponse> calculateRewards() {

        List<Transaction> transactions = getTransactions();

        Map<String, Map<Month, Integer>> rewardMap = new HashMap<>();

        for (Transaction tx : transactions) {

            if (tx.getAmount() < 0) {
                throw new InvalidTransactionException("Transaction amount cannot be negative");
            }

            int points = calculatePoints(tx.getAmount());

            rewardMap
                    .computeIfAbsent(tx.getCustomerId(), k -> new HashMap<>())
                    .merge(tx.getDate().getMonth(), points, Integer::sum);
        }

        List<CustomerRewardResponse> responses = new ArrayList<>();

        for (String customer : rewardMap.keySet()) {
            Map<Month, Integer> monthly = rewardMap.get(customer);

            List<MonthlyReward> monthlyRewards = monthly.entrySet()
                    .stream()
                    .map(e -> new MonthlyReward(e.getKey().toString(), e.getValue()))
                    .collect(Collectors.toList());

            int total = monthly.values().stream().mapToInt(Integer::intValue).sum();

            responses.add(new CustomerRewardResponse(customer, monthlyRewards, total));
        }

        return responses;
    }

    private int calculatePoints(double amount) {
        int points = 0;

        if (amount > 100) {
            points += (amount - 100) * 2;
            amount = 100;
        }
        if (amount > 50) {
            points += (amount - 50);
        }

        return points;
    }
}
