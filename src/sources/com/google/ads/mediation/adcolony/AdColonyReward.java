package com.google.ads.mediation.adcolony;

import com.google.android.gms.ads.rewarded.RewardItem;

/* loaded from: classes2.dex */
class AdColonyReward implements RewardItem {
    private final int rewardAmount;
    private final String rewardType;

    public AdColonyReward(String str, int i2) {
        this.rewardType = str;
        this.rewardAmount = i2;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public String getType() {
        return this.rewardType;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public int getAmount() {
        return this.rewardAmount;
    }
}
