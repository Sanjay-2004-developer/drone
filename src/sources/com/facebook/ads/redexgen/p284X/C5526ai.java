package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.ai */
/* loaded from: assets/audience_network.dex */
public class C5526ai extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C5525ah A00;
    public final /* synthetic */ Map A01;
    public final /* synthetic */ Map A02;

    public C5526ai(C5525ah c5525ah, Map map, Map map2) {
        this.A00 = c5525ah;
        this.A02 = map;
        this.A01 = map2;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C337212 c337212;
        C5371YA c5371ya;
        C337212 c3372122;
        c337212 = this.A00.A01;
        if (!TextUtils.isEmpty(c337212.A0Y())) {
            HashMap hashMap = new HashMap();
            Map<String, String> extraData = this.A02;
            hashMap.putAll(extraData);
            Map<String, String> extraData2 = this.A01;
            hashMap.putAll(extraData2);
            c5371ya = this.A00.A09;
            InterfaceC4419If A09 = c5371ya.A09();
            c3372122 = this.A00.A01;
            A09.A9i(c3372122.A0Y(), hashMap);
        }
    }
}
