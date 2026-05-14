package com.reward.RewardCal;

import com.reward.RewardCal.util.RewardUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UnitTest {

    @Test
    void testCalculatePoints() {
        assertEquals(90, RewardUtil.calculatePoints(120));
        assertEquals(30, RewardUtil.calculatePoints(80));
        assertEquals(0, RewardUtil.calculatePoints(40));
    }
}
