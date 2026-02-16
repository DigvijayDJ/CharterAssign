package com.Assignment.rewardSystem.controller;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RewardControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testRewardsEndpoint() {
        String response = restTemplate.getForObject("/api/rewards", String.class);
        assertThat(response).contains("C1");
        assertThat(response).contains("C2");
    }
}
