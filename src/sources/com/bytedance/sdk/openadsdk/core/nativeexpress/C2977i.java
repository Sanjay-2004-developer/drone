package com.bytedance.sdk.openadsdk.core.nativeexpress;

import com.bytedance.sdk.openadsdk.core.C2897g;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;

/* compiled from: ExpressEventManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.i */
/* loaded from: classes2.dex */
public class C2977i {
    /* renamed from: a */
    public static void m16686a(int i2, String str, String str2, AbstractC2944q abstractC2944q) {
        C3095b.m17787a().m17795a(C3093b.m17751b().m17754a(m16685a(str)).m17758c(str2).m17762e(abstractC2944q != null ? abstractC2944q.mo16336bc() : "").m17756b(i2).m17764f(C2897g.m15677a(i2)));
    }

    /* renamed from: a */
    private static int m16685a(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }
}
