package com.adcolony.sdk;

import com.adcolony.sdk.C0666e0;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* loaded from: classes.dex */
public class AdColonyZone {
    public static final int BANNER = 1;
    public static final int INTERSTITIAL = 0;

    @Deprecated
    public static final int NATIVE = 2;

    /* renamed from: a */
    private String f195a;

    /* renamed from: b */
    private String f196b;

    /* renamed from: c */
    private int f197c = 5;

    /* renamed from: d */
    private int f198d;

    /* renamed from: e */
    private int f199e;

    /* renamed from: f */
    private int f200f;

    /* renamed from: g */
    private int f201g;

    /* renamed from: h */
    private int f202h;

    /* renamed from: i */
    private int f203i;

    /* renamed from: j */
    private boolean f204j;

    /* renamed from: k */
    private boolean f205k;

    AdColonyZone(String str) {
        this.f195a = str;
    }

    /* renamed from: a */
    private int m143a(int i2) {
        if (C0653a.m162d() && !C0653a.m159b().m625E() && !C0653a.m159b().m626F()) {
            return i2;
        }
        m147b();
        return 0;
    }

    /* renamed from: b */
    void m150b(int i2) {
        this.f203i = i2;
    }

    /* renamed from: c */
    void m151c(int i2) {
        this.f197c = i2;
    }

    public int getPlayFrequency() {
        return m143a(this.f201g);
    }

    public int getRemainingViewsUntilReward() {
        return m143a(this.f199e);
    }

    public int getRewardAmount() {
        return m143a(this.f202h);
    }

    public String getRewardName() {
        return m144a(this.f196b);
    }

    public int getViewsPerReward() {
        return m143a(this.f200f);
    }

    public String getZoneID() {
        return m144a(this.f195a);
    }

    public int getZoneType() {
        return this.f198d;
    }

    public boolean isRewarded() {
        return this.f205k;
    }

    public boolean isValid() {
        return m146a(this.f204j);
    }

    /* renamed from: b */
    private void m147b() {
        new C0666e0.a().m427a("The AdColonyZone API is not available while AdColony is disabled.").m428a(C0666e0.f463h);
    }

    /* renamed from: a */
    private boolean m146a(boolean z) {
        if (C0653a.m162d() && !C0653a.m159b().m625E() && !C0653a.m159b().m626F()) {
            return z;
        }
        m147b();
        return false;
    }

    /* renamed from: a */
    private String m144a(String str) {
        return m145a(str, "");
    }

    /* renamed from: a */
    private String m145a(String str, String str2) {
        if (C0653a.m162d() && !C0653a.m159b().m625E() && !C0653a.m159b().m626F()) {
            return str;
        }
        m147b();
        return str2;
    }

    /* renamed from: a */
    void m149a(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        C0670f1 m335f = C0660c0.m335f(m537a, "reward");
        this.f196b = C0660c0.m337h(m335f, CampaignEx.JSON_KEY_REWARD_NAME);
        this.f202h = C0660c0.m333d(m335f, CampaignEx.JSON_KEY_REWARD_AMOUNT);
        this.f200f = C0660c0.m333d(m335f, "views_per_reward");
        this.f199e = C0660c0.m333d(m335f, "views_until_reward");
        this.f205k = C0660c0.m326b(m537a, "rewarded");
        this.f197c = C0660c0.m333d(m537a, "status");
        this.f198d = C0660c0.m333d(m537a, "type");
        this.f201g = C0660c0.m333d(m537a, "play_interval");
        this.f195a = C0660c0.m337h(m537a, AdColonyAdapterUtils.KEY_ZONE_ID);
        this.f204j = this.f197c != 1;
    }

    /* renamed from: a */
    int m148a() {
        return this.f203i;
    }
}
