package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.component.p231c.C2769b;
import com.bytedance.sdk.openadsdk.component.reward.C2810e;
import com.bytedance.sdk.openadsdk.component.reward.C2812g;
import com.bytedance.sdk.openadsdk.component.reward.C2815j;
import com.bytedance.sdk.openadsdk.component.reward.C2817l;

/* loaded from: classes2.dex */
public class TTC3Proxy {
    public static void verityPlayable(String str, int i2, String str2, String str3, String str4) {
        C2815j.m15204a(str, i2, str2, str3, str4);
    }

    public static void loadReward(Context context, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        adSlot.setDurationSlotType(7);
        C2817l.m15219a(context).m15232a(adSlot, new C2812g(pAGRewardedAdLoadListener));
    }

    public static void loadFull(Context context, AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        adSlot.setDurationSlotType(8);
        C2810e.m15171a(context).m15184a(adSlot, new C2769b(pAGInterstitialAdLoadListener));
    }

    /* renamed from: a */
    public static void m13665a(Context context) {
        try {
            C2817l.m15219a(context).m15230a();
        } catch (Throwable unused) {
        }
        try {
            C2810e.m15171a(context).m15182a();
        } catch (Throwable unused2) {
        }
    }
}
