package com.bytedance.sdk.component.adexpress.p165c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.C2172d;

/* compiled from: RitScreenUtils.java */
/* renamed from: com.bytedance.sdk.component.adexpress.c.d */
/* loaded from: classes2.dex */
public class C2169d {
    /* renamed from: a */
    public static boolean m11556a(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    /* renamed from: b */
    public static boolean m11557b(String str) {
        return C2172d.m11569b() && m11556a(str);
    }
}
