package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;

/* compiled from: MediationConfig.java */
/* loaded from: classes2.dex */
public class g implements Comparable<g> {

    /* renamed from: a, reason: collision with root package name */
    private final String f6764a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6765b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6766c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6767d;

    /* renamed from: e, reason: collision with root package name */
    private String f6768e;

    /* renamed from: f, reason: collision with root package name */
    private final int f6769f;

    /* renamed from: g, reason: collision with root package name */
    private final int f6770g;

    /* renamed from: h, reason: collision with root package name */
    private final String f6771h;

    public g(String str, String str2, int i2, int i3, String str3, int i4, int i5, String str4) {
        this.f6764a = str;
        this.f6765b = str2;
        this.f6766c = i2;
        this.f6767d = i3;
        this.f6768e = str3;
        if (TextUtils.isEmpty(str3)) {
            this.f6768e = "0";
        }
        this.f6769f = i4;
        this.f6770g = i5;
        this.f6771h = str4;
    }

    public int a() {
        return this.f6769f;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        if (this.f6769f < gVar.a()) {
            return -1;
        }
        return this.f6769f == gVar.a() ? 0 : 1;
    }
}
