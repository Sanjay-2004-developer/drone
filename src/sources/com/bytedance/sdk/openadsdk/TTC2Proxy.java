package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.component.C2778g;
import com.bytedance.sdk.openadsdk.component.p235g.C2779a;

/* loaded from: classes2.dex */
public class TTC2Proxy {
    private TTC2Proxy() {
    }

    public static void load(Context context, AdSlot adSlot, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener, int i2) {
        adSlot.setDurationSlotType(3);
        C2778g.m14670a(context).m14686a(adSlot, pAGAppOpenAdLoadListener, i2);
    }

    /* renamed from: a */
    public static void m13664a(Context context) {
        C2779a.m14691a(context);
    }
}
