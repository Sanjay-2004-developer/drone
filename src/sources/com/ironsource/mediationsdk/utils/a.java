package com.ironsource.mediationsdk.utils;

import com.ironsource.mediationsdk.IronSource;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f10577a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f10578b = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f10579c = false;

    public void a(IronSource.AD_UNIT ad_unit, boolean z) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            this.f10577a = z;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            this.f10578b = z;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            this.f10579c = z;
        }
    }

    public boolean a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return this.f10577a;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return this.f10578b;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return this.f10579c;
        }
        return false;
    }
}
