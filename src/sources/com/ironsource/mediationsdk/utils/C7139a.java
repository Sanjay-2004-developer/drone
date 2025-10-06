package com.ironsource.mediationsdk.utils;

import com.ironsource.mediationsdk.IronSource;

/* renamed from: com.ironsource.mediationsdk.utils.a */
/* loaded from: classes3.dex */
public class C7139a {

    /* renamed from: a */
    private boolean f16735a = false;

    /* renamed from: b */
    private boolean f16736b = false;

    /* renamed from: c */
    private boolean f16737c = false;

    /* renamed from: a */
    public void m22577a(IronSource.AD_UNIT ad_unit, boolean z) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            this.f16735a = z;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            this.f16736b = z;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            this.f16737c = z;
        }
    }

    /* renamed from: a */
    public boolean m22578a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return this.f16735a;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return this.f16736b;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return this.f16737c;
        }
        return false;
    }
}
