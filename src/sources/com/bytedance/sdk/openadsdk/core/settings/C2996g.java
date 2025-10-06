package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;

/* compiled from: MediationConfig.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.g */
/* loaded from: classes2.dex */
public class C2996g implements Comparable<C2996g> {

    /* renamed from: a */
    private final String f11894a;

    /* renamed from: b */
    private final String f11895b;

    /* renamed from: c */
    private final int f11896c;

    /* renamed from: d */
    private final int f11897d;

    /* renamed from: e */
    private String f11898e;

    /* renamed from: f */
    private final int f11899f;

    /* renamed from: g */
    private final int f11900g;

    /* renamed from: h */
    private final String f11901h;

    public C2996g(String str, String str2, int i2, int i3, String str3, int i4, int i5, String str4) {
        this.f11894a = str;
        this.f11895b = str2;
        this.f11896c = i2;
        this.f11897d = i3;
        this.f11898e = str3;
        if (TextUtils.isEmpty(str3)) {
            this.f11898e = "0";
        }
        this.f11899f = i4;
        this.f11900g = i5;
        this.f11901h = str4;
    }

    /* renamed from: a */
    public int m16929a() {
        return this.f11899f;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2996g c2996g) {
        if (this.f11899f < c2996g.m16929a()) {
            return -1;
        }
        return this.f11899f == c2996g.m16929a() ? 0 : 1;
    }
}
