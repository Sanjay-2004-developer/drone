package com.adcolony.sdk;

import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* loaded from: classes.dex */
public class AdColonyReward {

    /* renamed from: a */
    private int f188a;

    /* renamed from: b */
    private String f189b;

    /* renamed from: c */
    private String f190c;

    /* renamed from: d */
    private boolean f191d;

    AdColonyReward(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        this.f188a = C0660c0.m333d(m537a, CampaignEx.JSON_KEY_REWARD_AMOUNT);
        this.f189b = C0660c0.m337h(m537a, CampaignEx.JSON_KEY_REWARD_NAME);
        this.f191d = C0660c0.m326b(m537a, "success");
        this.f190c = C0660c0.m337h(m537a, AdColonyAdapterUtils.KEY_ZONE_ID);
    }

    public int getRewardAmount() {
        return this.f188a;
    }

    public String getRewardName() {
        return this.f189b;
    }

    public String getZoneID() {
        return this.f190c;
    }

    public boolean success() {
        return this.f191d;
    }
}
