package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3144d;

/* compiled from: AdPreference.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.c */
/* loaded from: classes2.dex */
public class C2883c {

    /* renamed from: a */
    private static volatile C2883c f10939a;

    private C2883c() {
    }

    /* renamed from: a */
    public static C2883c m15594a(Context context) {
        if (f10939a == null) {
            synchronized (C2883c.class) {
                if (f10939a == null) {
                    f10939a = new C2883c();
                }
            }
        }
        return f10939a;
    }

    /* renamed from: a */
    public void m15597a(String str, String str2) {
        C3144d.m18139a("ttopenadsdk", str, str2);
    }

    /* renamed from: b */
    public String m15600b(String str, String str2) {
        return C3144d.m18143b("ttopenadsdk", str, str2);
    }

    /* renamed from: a */
    public void m15595a(String str, int i2) {
        C3144d.m18136a("ttopenadsdk", str, Integer.valueOf(i2));
    }

    /* renamed from: b */
    public int m15598b(String str, int i2) {
        return C3144d.m18131a("ttopenadsdk", str, i2);
    }

    /* renamed from: a */
    public void m15596a(String str, long j2) {
        C3144d.m18137a("ttopenadsdk", str, Long.valueOf(j2));
    }

    /* renamed from: b */
    public Long m15599b(String str, long j2) {
        return Long.valueOf(C3144d.m18132a("ttopenadsdk", str, j2));
    }
}
