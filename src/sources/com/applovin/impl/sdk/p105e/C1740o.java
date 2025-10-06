package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.C1692c;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.e.o */
/* loaded from: classes.dex */
public class C1740o extends C1739n {
    private final C1692c aUk;

    public C1740o(C1692c c1692c, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super(C1693d.m8536cQ("adtoken_zone"), appLovinAdLoadListener, "TaskFetchTokenAd", c1760n);
        this.aUk = c1692c;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: HI */
    protected Map<String, String> mo8894HI() {
        HashMap hashMap = new HashMap(2);
        hashMap.put("adtoken", this.aUk.m8523mQ());
        hashMap.put("adtoken_prefix", this.aUk.m8521FQ());
        return hashMap;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    protected EnumC1691b getSource() {
        return EnumC1691b.REGULAR_AD_TOKEN;
    }
}
