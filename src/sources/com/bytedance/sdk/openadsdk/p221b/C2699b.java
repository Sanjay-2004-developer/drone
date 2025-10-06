package com.bytedance.sdk.openadsdk.p221b;

import com.ironsource.mediationsdk.C7098p;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: AdEventConstants.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.b */
/* loaded from: classes2.dex */
public class C2699b {

    /* renamed from: a */
    public static final Set<String> f9500a = new HashSet(Arrays.asList(CampaignEx.JSON_NATIVE_VIDEO_CLICK, C7098p.f16391u, "insight_log"));

    /* compiled from: AdEventConstants.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.b$a */
    public static class a {

        /* renamed from: a */
        public static int f9501a = 1;

        /* renamed from: b */
        public static int f9502b = 2;

        /* renamed from: c */
        public static int f9503c = 100;
    }

    /* renamed from: a */
    public static boolean m14197a(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
