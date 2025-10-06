package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.e.m */
/* loaded from: classes.dex */
public class C1738m extends C1739n {
    private final List<String> aUj;

    public C1738m(List<String> list, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super(C1693d.m8536cQ(m8912L(list)), appLovinAdLoadListener, "TaskFetchMultizoneAd", c1760n);
        this.aUj = Collections.unmodifiableList(list);
    }

    /* renamed from: L */
    private static String m8912L(List<String> list) {
        if (list != null && !list.isEmpty()) {
            return list.get(0);
        }
        throw new IllegalArgumentException("No zone identifiers specified");
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: HI */
    protected Map<String, String> mo8894HI() {
        HashMap hashMap = new HashMap(1);
        List<String> list = this.aUj;
        hashMap.put(AdColonyAdapterUtils.KEY_ZONE_IDS, CollectionUtils.implode(list, list.size()));
        return hashMap;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    protected EnumC1691b getSource() {
        return EnumC1691b.APPLOVIN_MULTIZONE;
    }
}
