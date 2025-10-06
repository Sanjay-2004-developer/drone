package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.C1692c;
import com.applovin.impl.sdk.p101ad.C1693d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.nativeAd.b */
/* loaded from: classes.dex */
public class C1771b extends C1772c {
    private final C1692c aHk;

    public C1771b(C1692c c1692c, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C1760n c1760n) {
        super(C1693d.m8536cQ("adtoken_zone"), "TaskFetchNativeTokenAd", appLovinNativeAdLoadListener, c1760n);
        this.aHk = c1692c;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: HI */
    protected Map<String, String> mo8894HI() {
        HashMap hashMap = new HashMap(2);
        hashMap.put("adtoken", this.aHk.m8523mQ());
        hashMap.put("adtoken_prefix", this.aHk.m8521FQ());
        return hashMap;
    }
}
