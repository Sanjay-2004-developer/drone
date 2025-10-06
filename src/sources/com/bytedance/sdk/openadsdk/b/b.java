package com.bytedance.sdk.openadsdk.b;

import com.ironsource.mediationsdk.p;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: AdEventConstants.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Set<String> f4675a = new HashSet(Arrays.asList(CampaignEx.JSON_NATIVE_VIDEO_CLICK, p.u, "insight_log"));

    /* compiled from: AdEventConstants.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static int f4676a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static int f4677b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static int f4678c = 100;
    }

    public static boolean a(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
