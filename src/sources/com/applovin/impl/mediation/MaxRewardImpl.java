package com.applovin.impl.mediation;

import com.applovin.mediation.MaxReward;

/* loaded from: classes.dex */
public class MaxRewardImpl implements MaxReward {
    private final int alr;

    /* renamed from: dp */
    private final String f5587dp;

    public static MaxReward createDefault() {
        return create(0, "");
    }

    public static MaxReward create(int i2, String str) {
        return new MaxRewardImpl(i2, str);
    }

    private MaxRewardImpl(int i2, String str) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
        }
        this.f5587dp = str;
        this.alr = i2;
    }

    @Override // com.applovin.mediation.MaxReward
    public final String getLabel() {
        return this.f5587dp;
    }

    @Override // com.applovin.mediation.MaxReward
    public final int getAmount() {
        return this.alr;
    }

    public String toString() {
        return "MaxReward{amount=" + this.alr + ", label=" + this.f5587dp + "}";
    }
}
