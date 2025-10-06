package com.bytedance.sdk.openadsdk.core;

import android.content.Context;

/* compiled from: AdPreference.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f5985a;

    private c() {
    }

    public static c a(Context context) {
        if (f5985a == null) {
            synchronized (c.class) {
                if (f5985a == null) {
                    f5985a = new c();
                }
            }
        }
        return f5985a;
    }

    public void a(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.d.d.a("ttopenadsdk", str, str2);
    }

    public String b(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.d.d.b("ttopenadsdk", str, str2);
    }

    public void a(String str, int i2) {
        com.bytedance.sdk.openadsdk.multipro.d.d.a("ttopenadsdk", str, Integer.valueOf(i2));
    }

    public int b(String str, int i2) {
        return com.bytedance.sdk.openadsdk.multipro.d.d.a("ttopenadsdk", str, i2);
    }

    public void a(String str, long j2) {
        com.bytedance.sdk.openadsdk.multipro.d.d.a("ttopenadsdk", str, Long.valueOf(j2));
    }

    public Long b(String str, long j2) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.d.d.a("ttopenadsdk", str, j2));
    }
}
